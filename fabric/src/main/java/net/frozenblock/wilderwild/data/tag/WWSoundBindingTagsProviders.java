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
import net.frozenblock.lib.tag.api.FrozenLibEntityTypeTags;
import net.frozenblock.wilderwild.data.frozenlib.WWSoundBindingProviders;
import net.minecraft.core.HolderLookup;

public final class WWSoundBindingTagsProviders {

	public static final class BoundEntitySounds extends FabricTagsProvider.EntityTypeTagsProvider {
		public BoundEntitySounds(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void addTags(HolderLookup.Provider arg) {
			this.builder(FrozenLibEntityTypeTags.EMITS_BOUND_SOUNDS).addAll(WWSoundBindingProviders.BOUND_ENTITIES);
		}
	}

	private WWSoundBindingTagsProviders() {}
}
