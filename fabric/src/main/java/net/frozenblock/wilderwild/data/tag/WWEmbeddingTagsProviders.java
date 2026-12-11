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

package net.frozenblock.wilderwild.data.tag;

import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.frozenblock.lib.embedding.api.BlockEmbedFamilies;
import net.frozenblock.lib.embedding.api.FrozenLibEmbedBlockTags;
import net.frozenblock.wilderwild.data.frozenlib.WWEmbedFamilyProviders;
import net.frozenblock.wilderwild.references.WWBlockItemIds;
import net.frozenblock.wilderwild.tag.WWBlockItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockTags;

public final class WWEmbeddingTagsProviders {

	public static final class MesogleaLogging extends FabricTagsProvider.BlockTagsProvider {
		public MesogleaLogging(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void addTags(HolderLookup.Provider arg) {
			this.builder(WWEmbedFamilyProviders.MESOGLEA_MEMBERS)
				.forceAddTag(WWBlockItemTags.MESOGLEA.block());
		}
	}

	public static final class Snowlogging extends FabricTagsProvider.BlockTagsProvider {
		public Snowlogging(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void addTags(HolderLookup.Provider arg) {
			this.builder(BlockEmbedFamilies.SNOW_LAYER_MEMBERS)
				.add(BlockItemIds.SNOW);
		}
	}

	public static final class ExtraWaterlogging extends FabricTagsProvider.BlockTagsProvider {
		public ExtraWaterlogging(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void addTags(HolderLookup.Provider arg) {
			this.builder(FrozenLibEmbedBlockTags.EMBEDS_WATER)
				.addOptionalTag(BlockTags.FENCE_GATES)
				.addOptionalTag(BlockTags.DOORS)
				.addOptionalTag(BlockTags.BEDS)
				.addOptionalTag(BlockTags.ANVIL)
				.addOptionalTag(BlockTags.FLOWER_POTS)
				.addOptionalTag(BlockTags.STAIRS)
				.addOptionalTag(BlockTags.SLABS)
				.addOptionalTag(BlockTags.FENCES)
				.addOptionalTag(BlockTags.PRESSURE_PLATES)
				.addOptionalTag(BlockTags.COPPER_CHESTS)
				.add(BlockItemIds.BELL, BlockItemIds.LECTERN, BlockItemIds.HOPPER, BlockItemIds.GRINDSTONE, BlockItemIds.STONECUTTER)
				.add(BlockItemIds.ENCHANTING_TABLE, BlockItemIds.BREWING_STAND, BlockItemIds.COMPOSTER, BlockItemIds.END_ROD, BlockItemIds.DAYLIGHT_DETECTOR)
				.add(BlockItemIds.CHEST, BlockItemIds.TRAPPED_CHEST, BlockItemIds.ENDER_CHEST, WWBlockItemIds.STONE_CHEST)
				.forceAddTag(WWBlockItemTags.HOLLOWED_LOGS.block())
				.forceAddTag(WWBlockItemTags.STRIPPED_HOLLOWED_LOGS.block());

			this.builder(FrozenLibEmbedBlockTags.WATER_FLOWS_THROUGH)
				.addOptionalTag(BlockTags.CHAINS)
				.addOptionalTag(BlockTags.LEAVES)
				.add(BlockItemIds.COBWEB.block(), BlockItemIds.BIG_DRIPLEAF.block(), BlockIds.BIG_DRIPLEAF_STEM, BlockItemIds.SMALL_DRIPLEAF.block(), BlockItemIds.SUGAR_CANE.block())
				.add(WWBlockItemIds.TUMBLEWEED, WWBlockItemIds.CATTAIL, WWBlockItemIds.BARNACLES);
		}
	}

	private WWEmbeddingTagsProviders() {}
}
