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

package net.frozenblock.wilderwild.mixin.projectile.thrown;

import net.frozenblock.wilderwild.config.WWItemConfig;
import net.frozenblock.wilderwild.registry.WWSoundEvents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableBallProjectile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ThrowableBallProjectile.class)
public class ThrowableBallProjectileMixin {

	@Inject(method = "getHitSound", at = @At("HEAD"), cancellable = true)
	public void wilderWild$snowballHitSound(CallbackInfoReturnable<SoundEvent> info) {
		if (!WWItemConfig.SNOWBALL_LANDING_SOUNDS.get()) return;
		if (ThrowableBallProjectile.class.cast(this) instanceof Snowball) info.setReturnValue(WWSoundEvents.SNOWBALL_LAND.get());
	}
}
