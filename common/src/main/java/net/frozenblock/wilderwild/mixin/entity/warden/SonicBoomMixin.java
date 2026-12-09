/*
 * Copyright 2025-2026 FrozenBlock
 * This file is part of Wilder Wild.
 *
 * This program is free software; you can modify it under
 * the terms of version 1 of the FrozenBlock Modding Oasis License
 * as published by FrozenBlock Modding Oasis.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * FrozenBlock Modding Oasis License for more details.
 *
 * You should have received a copy of the FrozenBlock Modding Oasis License
 * along with this program; if not, see <https://github.com/FrozenBlock/Licenses>.
 */

package net.frozenblock.wilderwild.mixin.entity.warden;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.function.Consumer;
import net.frozenblock.wilderwild.block.EchoGlassBlock;
import net.frozenblock.wilderwild.client.animation.definitions.impl.WilderWarden;
import net.frozenblock.wilderwild.entity.monster.warden.WilderSonicBoom;
import net.frozenblock.wilderwild.registry.WWBlocks;
import net.frozenblock.wilderwild.registry.WWSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.warden.SonicBoom;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.level.ClipBlockStateContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = SonicBoom.class, priority = 1001)
public class SonicBoomMixin implements WilderSonicBoom {

	@Unique
	private static SonicBoom wilderWild$currentBoom;
	@Unique
	private boolean wilderWild$particlesEnded = false;

	@ModifyVariable(
		method = "lambda$tick$2",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I"
		),
		name = "i"
	)
	private static int wilderWild$modifyInt(int i, @Local(name = "steps") int steps) {
		return ((WilderSonicBoom) wilderWild$currentBoom).wilderWild$particlesEnded() ? steps : i;
	}

	@Inject(
		method = "lambda$tick$2",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I",
			shift = At.Shift.BEFORE
		)
	)
	private static void wilderWild$stopParticles(
		Warden body, ServerLevel level, LivingEntity target, CallbackInfo info,
		@Local(name = "source") Vec3 source,
		@Local(name = "particlePos") Vec3 particlePos
	) {
		final BlockPos hitPos = wilderWild$isOccluded(level, source, particlePos);
		if (hitPos != null) ((WilderSonicBoom) wilderWild$currentBoom).wilderWild$endParticles();
	}

	@Inject(
		method = "lambda$tick$2",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/LivingEntity;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"
		),
		cancellable = true
	)
	private static void wilderWild$tick(Warden body, ServerLevel level, LivingEntity target, CallbackInfo info) {
		final Vec3 source = body.position().add(body.getAttachments().get(EntityAttachment.WARDEN_CHEST, 0, body.getYRot()));
		final Vec3 delta = target.getEyePosition().subtract(source);
		final Vec3 normalize = delta.normalize();

		for (int i = 1; i < Mth.floor(delta.length()) + 7; ++i) {
			final Vec3 vec34 = source.add(normalize.scale(i));
			final BlockPos hitPos = wilderWild$isOccluded(level, source, vec34);
			if (hitPos == null) continue;

			i = Mth.floor(delta.length()) + 10;
			info.cancel();
			final BlockState hitState = level.getBlockState(hitPos);
			if (hitState.getBlock() instanceof EchoGlassBlock) EchoGlassBlock.damage(level, hitPos, hitState, false);
		}
	}

	@ModifyExpressionValue(
		method = "lambda$tick$2",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/sounds/SoundEvents;WARDEN_SONIC_BOOM:Lnet/minecraft/sounds/SoundEvent;",
			opcode = Opcodes.GETSTATIC
		)
	)
	private static SoundEvent wilderWild$modifySound(
		SoundEvent original,
		Warden body
	) {
		return ((WilderWarden) body).wilderWild$isStella() ? WWSoundEvents.WARDEN_BRAP.get() : original;
	}

	@Unique
	@Nullable
	private static BlockPos wilderWild$isOccluded(Level level, Vec3 start, Vec3 end) {
		final Vec3 centerStart = new Vec3((double) Mth.floor(start.x) + 0.5D, (double) Mth.floor(start.y) + 0.5D, (double) Mth.floor(start.z) + 0.5D);
		final Vec3 centerEnd = new Vec3((double) Mth.floor(end.x) + 0.5D, (double) Mth.floor(end.y) + 0.5D, (double) Mth.floor(end.z) + 0.5D);
		BlockPos hitPos = null;
		boolean blocked = true;
		for (Direction direction : Direction.values()) {
			final Vec3 vec3d3 = centerStart.relative(direction, 9.999999747378752E-6D);
			final BlockHitResult hit = level.isBlockInLine(new ClipBlockStateContext(vec3d3, centerEnd, (state) -> state.is(WWBlocks.ECHO_GLASS.get())));
			if (hit.getType() != HitResult.Type.BLOCK) {
				blocked = false;
			} else {
				hitPos = hit.getBlockPos();
			}
		}
		if (blocked) return hitPos;
		return null;
	}

	@ModifyArg(
		method = "tick(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/monster/warden/Warden;J)V",
		at = @At(
			value = "INVOKE",
			target = "Ljava/util/Optional;ifPresent(Ljava/util/function/Consumer;)V",
			ordinal = 1
		)
	)
	private Consumer<? super LivingEntity> wilderWild$setCurrent(Consumer<? super LivingEntity> original) {
		return target -> {
			wilderWild$currentBoom = SonicBoom.class.cast(this);
			original.accept(target);
		};
	}

	@Inject(method = "stop(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/monster/warden/Warden;J)V", at = @At("TAIL"))
	private void wilderWild$reset(ServerLevel level, Warden body, long timestamp, CallbackInfo info) {
		this.wilderWild$particlesEnded = false;
	}

	@Unique
	@Override
	public boolean wilderWild$particlesEnded() {
		return this.wilderWild$particlesEnded;
	}

	@Unique
	@Override
	public void wilderWild$endParticles() {
		this.wilderWild$particlesEnded = true;
	}
}
