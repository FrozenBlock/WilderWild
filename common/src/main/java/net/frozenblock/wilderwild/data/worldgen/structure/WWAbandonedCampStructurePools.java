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

package net.frozenblock.wilderwild.data.worldgen.structure;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.function.Function;
import lombok.experimental.UtilityClass;
import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.data.worldgen.placement.WWTreePlacements;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.AbandonedCampStructurePools;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
@UtilityClass
public final class WWAbandonedCampStructurePools {
	public static final AbandonedCampStructurePools.AbandonedCampStructure MAPLE_FOREST = new AbandonedCampStructurePools.AbandonedCampStructure(
		Pools.parseKey(WWConstants.string("abandoned_camp/camp/maple_forest")),
		Pools.parseKey(WWConstants.string("abandoned_camp/tent/maple_forest")),
		"maple_forest"
	);
	private static final List<String> DEFAULT_CAMP_TYPES = List.of("chest", "barrel", "special");

	public static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
		final HolderGetter<StructureTemplatePool> pools = context.lookup(Registries.TEMPLATE_POOL);
		final Holder<StructureTemplatePool> empty = pools.getOrThrow(Pools.EMPTY);
		bootstrapTrees(context, empty);
		bootstrapCampsitePools(context, empty);
	}

	private static void bootstrapTrees(BootstrapContext<StructureTemplatePool> context, Holder<StructureTemplatePool> empty) {
		final HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
		registerTree(context, empty, placedFeatures, "yellow_maple", WWTreePlacements.MAPLE.yellow().getLitterVariantHolder().unwrapKey().get());
		registerTree(context, empty, placedFeatures, "orange_maple", WWTreePlacements.MAPLE.orange().getLitterVariantHolder().unwrapKey().get());
		registerTree(context, empty, placedFeatures, "red_maple", WWTreePlacements.MAPLE.red().getLitterVariantHolder().unwrapKey().get());
	}

	private static void bootstrapCampsitePools(BootstrapContext<StructureTemplatePool> context, Holder<StructureTemplatePool> empty) {
		registerTentPool(context, empty, MAPLE_FOREST);
		registerCampsitePool(context, empty, MAPLE_FOREST);
	}

	// Vanilla's own helpers register every pool and template under the minecraft namespace.
	private static void registerTree(
		BootstrapContext<StructureTemplatePool> context,
		Holder<StructureTemplatePool> empty,
		HolderGetter<PlacedFeature> placedFeatures,
		String name,
		ResourceKey<PlacedFeature> tree
	) {
		context.register(
			Pools.createKey(WWConstants.id("abandoned_camp/trees/" + name)),
			new StructureTemplatePool(empty, ImmutableList.of(Pair.of(StructurePoolElement.feature(placedFeatures.getOrThrow(tree)), 1)), StructureTemplatePool.Projection.RIGID)
		);
	}

	private static void registerTentPool(BootstrapContext<StructureTemplatePool> context, Holder<StructureTemplatePool> empty, AbandonedCampStructurePools.AbandonedCampStructure camp) {
		final ImmutableList.Builder<Pair<Function<StructureTemplatePool.Projection, ? extends StructurePoolElement>, Integer>> elements = ImmutableList.builder();
		for (int i = 1; i <= 10; i++) {
			elements.add(Pair.of(StructurePoolElement.legacy(WWConstants.string("abandoned_camp/tent/" + camp.name() + "/tent_" + camp.name() + "_" + i)), 1));
		}
		context.register(camp.tentStructureDirectory(), new StructureTemplatePool(empty, elements.build(), StructureTemplatePool.Projection.RIGID));
	}

	private static void registerCampsitePool(BootstrapContext<StructureTemplatePool> context, Holder<StructureTemplatePool> empty, AbandonedCampStructurePools.AbandonedCampStructure camp) {
		final ImmutableList.Builder<Pair<Function<StructureTemplatePool.Projection, ? extends StructurePoolElement>, Integer>> elements = ImmutableList.builder();
		for (String type : DEFAULT_CAMP_TYPES) {
			for (int i = 1; i <= 15; i++) {
				elements.add(Pair.of(StructurePoolElement.legacy("abandoned_camp/camp/default/campsite_default_" + type + "_" + i), 1));
			}
		}
		for (int i = 1; i <= 4; i++) {
			elements.add(Pair.of(StructurePoolElement.legacy(WWConstants.string("abandoned_camp/camp/" + camp.name() + "/campsite_" + camp.name() + "_" + i)), 1));
		}
		context.register(camp.campStructureDirectory(), new StructureTemplatePool(empty, elements.build(), StructureTemplatePool.Projection.RIGID));
	}
}
