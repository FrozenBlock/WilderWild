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

import com.llamalad7.mixinextras.sugar.Local;
import net.frozenblock.wilderwild.config.WWItemConfig;
import net.frozenblock.wilderwild.registry.WWSoundEvents;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractThrownPotion.class)
public class AbstractThrownPotionMixin {

	@Inject(
		method = "onHit",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;levelEvent(ILnet/minecraft/core/BlockPos;I)V"
		)
	)
	public void wilderWild$onHit(
		HitResult hitResult, CallbackInfo info,
		@Local(name = "potion") PotionContents potion
	) {
		if (!WWItemConfig.POTION_LANDING_SOUNDS.get()) return;
		final AbstractThrownPotion thrownPotion = AbstractThrownPotion.class.cast(this);
		thrownPotion.playSound(WWSoundEvents.POTION_SPLASH.get(), 1F, 1F);
		if (potion.hasEffects()) thrownPotion.playSound(WWSoundEvents.POTION_MAGIC.get(), 1F, 1F + (thrownPotion.getRandom().nextFloat() * 0.2F));
	}
}
