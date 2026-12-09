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

package net.frozenblock.wilderwild.mixin.item.trim;

import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.registry.WWTrimMaterials;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.ArrayList;
import java.util.Arrays;

@Mixin(TrimMaterials.Palette.class)
public class TrimMaterialsPaletteMixin { // In common mixins.json

	@SuppressWarnings("InvokerTarget")
	@Invoker("<init>")
	private static TrimMaterials.Palette newPalette(
		String enumName,
		int ordinal,
		String name
	) {
		throw new AssertionError("Mixin injection failed - Wilder Wild TrimMaterialsPaletteMixin");
	}

	@SuppressWarnings("ShadowTarget")
	@Shadow
	@Final
	@Mutable
	private static TrimMaterials.Palette[] $VALUES;

	@Inject(
		method = "<clinit>",
		at = @At(
			value = "FIELD",
			opcode = Opcodes.PUTSTATIC,
			target = "Lnet/minecraft/world/item/equipment/trim/TrimMaterials$Palette;$VALUES:[Lnet/minecraft/world/item/equipment/trim/TrimMaterials$Palette;",
			shift = At.Shift.AFTER
		)
	)
	private static void wilderwild$addPearl(CallbackInfo info) {
		final var modifiers = new ArrayList<>(Arrays.asList($VALUES));
		final int ordinal = modifiers.getLast().ordinal() + 1;

		final TrimMaterials.Palette pearl = newPalette("WILDERWILD_PEARL", ordinal, WWConstants.safeString("pearl"));
		modifiers.add(pearl);
		WWTrimMaterials.WWPalettes.WILDERWILD_PEARL = pearl;

		$VALUES = modifiers.toArray(new TrimMaterials.Palette[0]);
	}
}
