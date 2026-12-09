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

package net.frozenblock.wilderwild.mixin.projectile.thrown.potion;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.frozenblock.wilderwild.config.WWItemConfig;
import net.frozenblock.wilderwild.registry.WWSoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.monster.Creeper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Creeper.class)
public final class CreeperMixin {

	@ModifyExpressionValue(
		method = "spawnLingeringCloud",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"
		)
	)
	public boolean wilderWild$spawnLingeringCloud(boolean original) {
		if (!original || !WWItemConfig.POTION_LANDING_SOUNDS.get()) return original;
		final Creeper creeper = Creeper.class.cast(this);
		final RandomSource random = creeper.getRandom();
		creeper.playSound(WWSoundEvents.POTION_MAGIC.get(), 1F, 1F + (random.nextFloat() * 0.2F));
		creeper.playSound(WWSoundEvents.POTION_LINGERING.get(), 1F, 1F + (random.nextFloat() * 0.2F));
		return original;
	}
}
