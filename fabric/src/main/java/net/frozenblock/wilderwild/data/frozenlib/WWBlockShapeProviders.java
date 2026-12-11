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
import net.frozenblock.lib.block.api.shape.definition.TypedShapeDefinition;
import net.frozenblock.lib.data.api.BlockShapeProvider;
import net.frozenblock.wilderwild.tag.WWBlockItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;

public final class WWBlockShapeProviders {

	public static final class MesogleaLogging extends BlockShapeProvider {
		public MesogleaLogging(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void generate(HolderLookup.Provider registries, BiConsumer<Identifier, BlockShapeOverride> files) {
			files.accept(WWEmbedFamilyProviders.MESOGLEA, BlockShapeOverride.of(BlockList.of(WWBlockItemTags.MESOGLEA.block()))
				.body(TypedShapeDefinition.EMPTY));
		}
	}

	private WWBlockShapeProviders() {}
}
