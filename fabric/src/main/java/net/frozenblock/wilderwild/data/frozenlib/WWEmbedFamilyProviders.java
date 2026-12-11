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
import net.frozenblock.lib.data.api.EmbedFamilyProvider;
import net.frozenblock.lib.embedding.api.BlockEmbedFamilies;
import net.frozenblock.lib.embedding.api.EmbedRole;
import net.frozenblock.lib.embedding.api.EmbedSelectors;
import net.frozenblock.lib.embedding.api.FrozenLibEmbedBlockTags;
import net.frozenblock.lib.embedding.api.family.EmbedEntry;
import net.frozenblock.lib.embedding.api.family.EmbedFamilyFile;
import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.references.WWBlockItemIds;
import net.frozenblock.wilderwild.tag.WWBlockItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class WWEmbedFamilyProviders {
	public static final Identifier MESOGLEA = WWConstants.id("mesoglea");
	public static final TagKey<Block> MESOGLEA_MEMBERS = BlockEmbedFamilies.blockMembers(MESOGLEA);

	public static final class MesogleaLogging extends EmbedFamilyProvider {
		public MesogleaLogging(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void generate(HolderLookup.Provider registries, BiConsumer<Identifier, EmbedFamilyFile> files) {
			files.accept(MESOGLEA, EmbedFamilyFile.block()
				.embeds(
					EmbedRole.INSIDE,
					EmbedEntry.selector(EmbedSelectors.WATERLOGGABLE),
					EmbedEntry.tag(FrozenLibEmbedBlockTags.EMBEDS_WATER),
					EmbedEntry.tag(FrozenLibEmbedBlockTags.DIVIDES_FLUIDS),
					EmbedEntry.tag(FrozenLibEmbedBlockTags.WATER_FLOWS_THROUGH)
				));
		}
	}

	public static final class Snowlogging extends EmbedFamilyProvider {
		public Snowlogging(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void generate(HolderLookup.Provider registries, BiConsumer<Identifier, EmbedFamilyFile> files) {
			files.accept(BlockEmbedFamilies.SNOW_LAYER, EmbedFamilyFile.block()
				.embeds(
					EmbedRole.LAYER,
					EmbedEntry.selector(EmbedSelectors.VEGETATION),
					EmbedEntry.tag(BlockTags.FENCES),
					EmbedEntry.tag(BlockTags.FENCE_GATES),
					EmbedEntry.tag(BlockTags.WALLS),
					EmbedEntry.tag(BlockTags.COPPER_CHESTS),
					EmbedEntry.block(BlockItemIds.BAMBOO.block()),
					EmbedEntry.block(BlockIds.BAMBOO_SAPLING),
					EmbedEntry.block(BlockItemIds.CHEST.block()),
					EmbedEntry.block(BlockItemIds.COBWEB.block()),
					EmbedEntry.block(BlockItemIds.ENDER_CHEST.block()),
					EmbedEntry.block(BlockItemIds.ICICLE.block()),
					EmbedEntry.block(BlockItemIds.SHELF_MUSHROOM.block()),
					EmbedEntry.block(BlockItemIds.SUGAR_CANE.block()),
					EmbedEntry.block(BlockItemIds.TRAPPED_CHEST.block()),
					EmbedEntry.block(BlockItemIds.VINE.block()),
					EmbedEntry.block(WWBlockItemIds.STONE_CHEST.block())
				)
				.neverEmbeds(
					EmbedRole.LAYER,
					EmbedEntry.tag(WWBlockItemTags.LEAF_LITTERS.block()),
					EmbedEntry.block(BlockItemIds.LILY_PAD.block()),
					EmbedEntry.block(BlockItemIds.SEA_PICKLE.block()),
					EmbedEntry.block(BlockItemIds.SEAGRASS.block()),
					EmbedEntry.block(BlockIds.TALL_SEAGRASS),
					EmbedEntry.block(WWBlockItemIds.ALGAE.block()),
					EmbedEntry.block(WWBlockItemIds.SEA_ANEMONE.block()),
					EmbedEntry.block(WWBlockItemIds.SEA_WHIP.block()),
					EmbedEntry.block(WWBlockItemIds.TUBE_WORMS.block())
				));
		}
	}

	public static final class WaterloggedFreezing extends EmbedFamilyProvider {
		public WaterloggedFreezing(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void generate(HolderLookup.Provider registries, BiConsumer<Identifier, EmbedFamilyFile> files) {
			files.accept(BlockEmbedFamilies.WATER, EmbedFamilyFile.fluid().encasesNative());
		}
	}

	private WWEmbedFamilyProviders() {}
}
