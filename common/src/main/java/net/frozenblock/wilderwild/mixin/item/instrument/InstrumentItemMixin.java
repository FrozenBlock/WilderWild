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

package net.frozenblock.wilderwild.mixin.item.instrument;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.frozenblock.lib.sound.api.bound.BoundSoundConditions;
import net.frozenblock.lib.sound.api.bound.BoundSoundSettings;
import net.frozenblock.lib.sound.api.bound.BoundSounds;
import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.config.WWItemConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.InstrumentItem;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(InstrumentItem.class)
public final class InstrumentItemMixin {

	@Unique
	private static final Identifier WILDERWILD$INSTRUMENT_SOUND = WWConstants.id("instrument");

	@WrapOperation(
		method = "play",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"
		)
	)
	private static void wilderWild$playRestrictionSound(
		Level level, Entity except, Entity sourceEntity, SoundEvent sound, SoundSource source, float volume, float pitch, Operation<Void> original
	) {
		if (WWItemConfig.RESTRICT_INSTRUMENT_SOUNDS.get()) {
			if (level.isClientSide()) return;
			BoundSounds.play(
				sourceEntity,
				WILDERWILD$INSTRUMENT_SOUND,
				BuiltInRegistries.SOUND_EVENT.wrapAsHolder(sound),
				source,
				volume,
				pitch,
				BoundSoundSettings.oneShot().keepWhile(BoundSoundConditions.USING_ITEM)
			);
			return;
		}

		original.call(level, except, sourceEntity, sound, source, volume, pitch);
	}

	@WrapWithCondition(
		method = "use",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/ItemCooldowns;addCooldown(Lnet/minecraft/world/item/ItemStack;I)V"
		)
	)
	private boolean wilderWild$bypassCooldown(ItemCooldowns instance, ItemStack item, int time) {
		return !WWItemConfig.RESTRICT_INSTRUMENT_SOUNDS.get();
	}
}
