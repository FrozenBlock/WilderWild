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
import net.frozenblock.lib.data.api.BlockOverlayProvider;
import net.frozenblock.lib.embedding.api.overlay.BlockOverlayFile;
import net.frozenblock.wilderwild.WWConstants;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Half;

public final class WWBlockOverlayProviders {

	public static final class SandstoneOverlays extends BlockOverlayProvider {
		public SandstoneOverlays(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void generate(HolderLookup.Provider registries, BiConsumer<Identifier, BlockOverlayFile> files) {
			files.accept(WWConstants.id("sandstone"), sandstone(
				"sandstone", BlockItemIds.SANDSTONE, BlockItemIds.SANDSTONE_STAIRS, BlockItemIds.SANDSTONE_SLAB, BlockItemIds.SANDSTONE_WALL
			));
			files.accept(WWConstants.id("red_sandstone"), sandstone(
				"red_sandstone", BlockItemIds.RED_SANDSTONE, BlockItemIds.RED_SANDSTONE_STAIRS, BlockItemIds.RED_SANDSTONE_SLAB, BlockItemIds.RED_SANDSTONE_WALL
			));
		}

		private static BlockOverlayFile sandstone(String name, BlockItemId block, BlockItemId stairs, BlockItemId slab, BlockItemId wall) {
			final Identifier base = Identifier.withDefaultNamespace("block/" + name);
			final Identifier top = base.withSuffix("_top");
			final Identifier bottom = base.withSuffix("_bottom");
			final StatePropertiesPredicate.Builder upsideDown = StatePropertiesPredicate.Builder.properties().hasProperty(BlockStateProperties.HALF, Half.TOP);
			return BlockOverlayFile.of(BlockList.of(block.block(), stairs.block(), slab.block(), wall.block()))
				.texture(BlockOverlayFile.Texture.sprite(bottom)
					.faces(BlockOverlayFile.TextureFace.SIDE)
					.connected(BlockOverlayFile.Neighbor.UP))
				.texture(BlockOverlayFile.Texture.sprite(WWConstants.id("block/" + name + "_slab_side"))
					.faces(BlockOverlayFile.TextureFace.SIDE)
					.topEdge(8F))
				.texture(BlockOverlayFile.Texture.sprite(WWConstants.id("block/" + name + "_wall_side_low"))
					.faces(BlockOverlayFile.TextureFace.SIDE)
					.topEdge(14F))
				.texture(BlockOverlayFile.Texture.sprite(top)
					.faces(BlockOverlayFile.TextureFace.TOP)
					.replace(base))
				.texture(BlockOverlayFile.Texture.sprite(bottom)
					.faces(BlockOverlayFile.TextureFace.BOTTOM)
					.replace(base))
				.texture(BlockOverlayFile.Texture.sprite(bottom)
					.faces(BlockOverlayFile.TextureFace.BOTTOM)
					.state(upsideDown)
					.replace(top))
				.texture(BlockOverlayFile.Texture.sprite(top)
					.faces(BlockOverlayFile.TextureFace.TOP)
					.state(upsideDown)
					.replace(bottom));
		}
	}

	public static final class SnowOverlays extends BlockOverlayProvider {
		public SnowOverlays(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void generate(HolderLookup.Provider registries, BiConsumer<Identifier, BlockOverlayFile> files) {
			files.accept(WWConstants.id("snow"), BlockOverlayFile.of(BlockList.of(BlockItemIds.SNOW.block()))
				.connectsTo(BlockList.of(BlockItemIds.SNOW.block(), BlockItemIds.SNOW_BLOCK.block(), BlockItemIds.POWDER_SNOW.block()))
				.cast(BlockOverlayFile.Cast.toward(BlockOverlayFile.Toward.DOWN_SIDES)
					.faces(BlockOverlayFile.Face.SIDE)
					.notOnto(BlockList.of(BlockItemIds.VINE.block(), BlockItemIds.SEAGRASS.block(), BlockIds.TALL_SEAGRASS))
					.texture(Identifier.withDefaultNamespace("block/grass_block_snow"), 5)));
		}
	}

	private WWBlockOverlayProviders() {}
}
