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

package net.frozenblock.wilderwild.mixin.client.block.sculk_shrieker;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.frozenblock.wilderwild.config.WWBlockConfig;
import net.frozenblock.wilderwild.registry.WWParticleTypes;
import net.frozenblock.wilderwild.registry.WWSoundEvents;
import net.mehvahdjukaar.candlelight.api.ClientOnly;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelEventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.SculkShriekerBlock;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@ClientOnly
@Mixin(LevelEventHandler.class)
public class LevelEventHandlerMixin {

	@Shadow
	@Final
	private ClientLevel level;

	@ModifyExpressionValue(
		method = "levelEvent",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;getValueOrElse(Lnet/minecraft/world/level/block/state/properties/Property;Ljava/lang/Comparable;)Ljava/lang/Comparable;",
			ordinal = 0
		),
		slice = @Slice(
			from = @At(
				value = "NEW",
				target = "Lnet/minecraft/core/particles/ShriekParticleOption;"
			)
		)
	)
	private Comparable<Boolean> wilderWild$shriekerGargle(Comparable<Boolean> original, int eventType, BlockPos pos, int data) {
		if (original.compareTo(true) == 0 && this.level != null && WWBlockConfig.SHRIEKER_GARGLING.get()) {
			final double x = (double) pos.getX() + 0.5D;
			final double y = (double) pos.getY() + SculkShriekerBlock.TOP_Y;
			final double z = (double) pos.getZ() + 0.5D;

			this.level.playLocalSound(
				x, y, z,
				WWSoundEvents.SCULK_SHRIEKER_GARGLE.get(),
				SoundSource.BLOCKS,
				2.0F,
				0.6F + this.level.getRandom().nextFloat() * 0.4F,
				false
			);

			this.level.addParticle(
				WWParticleTypes.SHRIEKER_BUBBLE_SPAWNER.get(),
				x, y, z,
				0D, 0D, 0D
			);
		}

		return original;
	}
}
