/*
 * Copyright 2026 FrozenBlock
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

package net.frozenblock.wilderwild.mixin.item.crossbow;

import java.util.ArrayList;
import java.util.Arrays;
import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.item.impl.WWCrossbowChargeType;
import net.minecraft.world.item.CrossbowItem;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CrossbowItem.ChargeType.class)
public class CrossbowItemChargeTypeMixin { // In common mixins.json

	@SuppressWarnings("InvokerTarget")
	@Invoker("<init>")
	private static CrossbowItem.ChargeType newType(
		String enumName,
		int ordinal,
		String name
	) {
		throw new AssertionError("Mixin injection failed - Wilder Wild CrossbowItemChargeTypeMixin");
	}

	@SuppressWarnings("ShadowTarget")
	@Shadow
	@Final
	@Mutable
	private static CrossbowItem.ChargeType[] $VALUES;

	@Inject(
		method = "<clinit>",
		at = @At(
			value = "FIELD",
			opcode = Opcodes.PUTSTATIC,
			target = "Lnet/minecraft/world/item/CrossbowItem$ChargeType;$VALUES:[Lnet/minecraft/world/item/CrossbowItem$ChargeType;",
			shift = At.Shift.AFTER
		)
	)
	private static void wilderwild$addHarpoon(CallbackInfo info) {
		final var modifiers = new ArrayList<>(Arrays.asList($VALUES));
		final int ordinal = modifiers.getLast().ordinal() + 1;

		final CrossbowItem.ChargeType harpoon = newType("WILDERWILD_HARPOON", ordinal, WWConstants.safeString("harpoon"));
		modifiers.add(harpoon);
		WWCrossbowChargeType.WILDERWILD_HARPOON = harpoon;

		$VALUES = modifiers.toArray(new CrossbowItem.ChargeType[0]);
	}
}
