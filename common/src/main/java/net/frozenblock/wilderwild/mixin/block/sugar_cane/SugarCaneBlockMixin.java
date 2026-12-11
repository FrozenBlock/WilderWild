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

package net.frozenblock.wilderwild.mixin.block.sugar_cane;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.frozenblock.lib.embedding.api.EmbeddedFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SugarCaneBlock.class)
public final class SugarCaneBlockMixin {

	@ModifyReturnValue(method = "canSurvive", at = @At("RETURN"))
	private boolean wilderWild$surviveInShallowWater(
		boolean original,
		@Local(argsOnly = true) BlockState state,
		@Local(argsOnly = true) LevelReader level,
		@Local(argsOnly = true) BlockPos pos
	) {
		if (original || !level.getBlockState(pos.below()).is(BlockTags.SUPPORTS_SUGAR_CANE)) return original;

		final FluidState fluid = level.getFluidState(pos);
		return fluid.is(FluidTags.SUPPORTS_SUGAR_CANE_ADJACENTLY)
			&& EmbeddedFluids.canLog(state, fluid)
			&& !level.getFluidState(pos.above()).is(FluidTags.SUPPORTS_SUGAR_CANE_ADJACENTLY);
	}
}
