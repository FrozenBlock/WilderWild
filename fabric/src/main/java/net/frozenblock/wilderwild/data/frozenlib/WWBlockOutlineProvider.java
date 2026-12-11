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

package net.frozenblock.wilderwild.data.frozenlib;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.frozenblock.lib.block.api.BlockList;
import net.frozenblock.lib.block.api.shape.BlockShapeOverride;
import net.frozenblock.lib.data.api.BlockOutlineProvider;
import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.references.WWBlockItemIds;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

public final class WWBlockOutlineProvider extends BlockOutlineProvider {

	public WWBlockOutlineProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void generate(HolderLookup.Provider registries, BiConsumer<Identifier, BlockShapeOverride> files) {
		files.accept(WWConstants.id("stone_chest"), BlockShapeOverride.of(BlockList.of(WWBlockItemIds.STONE_CHEST.block()))
			.connect(BlockShapeOverride.Connection.to(ChestBlock.FACING)
				.turned(BlockShapeOverride.Turn.CLOCKWISE)
				.state(StatePropertiesPredicate.Builder.properties().hasProperty(ChestBlock.TYPE, ChestType.LEFT)))
			.connect(BlockShapeOverride.Connection.to(ChestBlock.FACING)
				.turned(BlockShapeOverride.Turn.COUNTERCLOCKWISE)
				.state(StatePropertiesPredicate.Builder.properties().hasProperty(ChestBlock.TYPE, ChestType.RIGHT))));

		files.accept(WWConstants.id("tall_plants"), BlockShapeOverride.of(BlockList.of(
				WWBlockItemIds.DATURA.block(),
				WWBlockItemIds.MILKWEED.block(),
				WWBlockItemIds.CATTAIL.block(),
				WWBlockItemIds.SHRUB.block(),
				WWBlockItemIds.FROZEN_TALL_GRASS.block(),
				WWBlockItemIds.FROZEN_LARGE_FERN.block()
			))
			.connect(BlockShapeOverride.Connection.to(Direction.UP)
				.state(StatePropertiesPredicate.Builder.properties().hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.LOWER)))
			.connect(BlockShapeOverride.Connection.to(Direction.DOWN)
				.state(StatePropertiesPredicate.Builder.properties().hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.UPPER))));
	}
}
