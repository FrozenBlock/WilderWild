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

package net.frozenblock.wilderwild.data;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.frozenblock.lib.data.api.SubPackProvider;
import net.frozenblock.lib.feature_flag.api.FeatureFlagApi;
import net.frozenblock.lib.registry.FrozenLibRegistries;
import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.block.leaves.FallingLeafDatas;
import net.frozenblock.wilderwild.block.termite.TermiteBlockBehaviors;
import net.frozenblock.wilderwild.data.advancement.WWAdvancementProvider;
import net.frozenblock.wilderwild.data.block.WWClipGroups;
import net.frozenblock.wilderwild.data.frozenlib.WWAudioFilterProviders;
import net.frozenblock.wilderwild.data.frozenlib.WWBlockOutlineProvider;
import net.frozenblock.wilderwild.data.frozenlib.WWBlockOverlayProviders;
import net.frozenblock.wilderwild.data.frozenlib.WWBlockShapeProviders;
import net.frozenblock.wilderwild.data.frozenlib.WWEmbedFamilyProviders;
import net.frozenblock.wilderwild.data.frozenlib.WWSoundBindingProviders;
import net.frozenblock.wilderwild.data.loot.WWBlockInteractionLootProvider;
import net.frozenblock.wilderwild.data.loot.WWBlockLootProvider;
import net.frozenblock.wilderwild.data.loot.WWEntityLootProvider;
import net.frozenblock.wilderwild.data.model.WWModelProvider;
import net.frozenblock.wilderwild.data.numberprovider.WWContextIntProviderProvider;
import net.frozenblock.wilderwild.data.recipe.WWBrewingRecipeProvider;
import net.frozenblock.wilderwild.data.recipe.WWColoredRecipeProvider;
import net.frozenblock.wilderwild.data.recipe.WWFoodRecipeProvider;
import net.frozenblock.wilderwild.data.recipe.WWRecipeProvider;
import net.frozenblock.wilderwild.data.recipe.WWWoodSetRecipeProvider;
import net.frozenblock.wilderwild.data.sound.WWBlockSoundSetOverrides;
import net.frozenblock.wilderwild.data.sound.WWPlayerDamageTypeSounds;
import net.frozenblock.wilderwild.data.tag.WWBiomeTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWBlockSoundSetTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWBlockTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWDamageTypeTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWEmbeddingTagsProviders;
import net.frozenblock.wilderwild.data.tag.WWEnchantmentTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWEntityTypeTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWFeatureTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWFluidTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWGameEventTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWItemTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWPlacedFeatureTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWSoundBindingTagsProviders;
import net.frozenblock.wilderwild.data.tag.WWSoundEventTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWStructureTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWTimelineTagsProvider;
import net.frozenblock.wilderwild.data.tag.WWVillagerTradesTagsProvider;
import net.frozenblock.wilderwild.data.trading.WWVillagerTrades;
import net.frozenblock.wilderwild.data.wilder_aquatic.WAAdvancementProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WABiomeTagsProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WABlockLootProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WABlockTagsProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WAEnchantmentTagsProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WAEntityLootProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WAEntityTypeTagsProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WAEquipmentLootProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WAItemTagsProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WARecipeProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WARegistryProvider;
import net.frozenblock.wilderwild.data.wilder_aquatic.WAShearingLootProvider;
import net.frozenblock.wilderwild.data.worldgen.material.WWMaterialConditions;
import net.frozenblock.wilderwild.data.worldgen.material.WWMaterialRules;
import net.frozenblock.wilderwild.data.worldgen.modification.WWAquaticFeatureModifications;
import net.frozenblock.wilderwild.data.worldgen.modification.WWBiomeColorModifications;
import net.frozenblock.wilderwild.data.worldgen.modification.WWCaveFeatureModifications;
import net.frozenblock.wilderwild.data.worldgen.modification.WWEnvironmentAttributeModifications;
import net.frozenblock.wilderwild.data.worldgen.modification.WWFlowerFeatureModifications;
import net.frozenblock.wilderwild.data.worldgen.modification.WWMiscFeatureModifications;
import net.frozenblock.wilderwild.data.worldgen.modification.WWMobSpawnModifications;
import net.frozenblock.wilderwild.data.worldgen.modification.WWTreeFeatureModifications;
import net.frozenblock.wilderwild.data.worldgen.modification.WWVegetationFeatureModifications;
import net.frozenblock.wilderwild.data.worldgen.noise.WWNoises;
import net.frozenblock.wilderwild.data.worldgen.structure.WWAbandonedCampStructurePools;
import net.frozenblock.wilderwild.data.worldgen.structure.WWStructureMusic;
import net.frozenblock.wilderwild.data.worldgen.structure.WWStructureProcessorListAdditions;
import net.frozenblock.wilderwild.data.worldgen.structure.WWStructures;
import net.frozenblock.wilderwild.entity.ambient.butterfly.ButterflyVariants;
import net.frozenblock.wilderwild.entity.ambient.firefly.FireflyVariants;
import net.frozenblock.wilderwild.entity.animal.cow.MoobloomVariants;
import net.frozenblock.wilderwild.entity.animal.crab.CrabVariants;
import net.frozenblock.wilderwild.entity.animal.jellyfish.JellyfishVariants;
import net.frozenblock.wilderwild.entity.monster.skeleton.SunkenVariants;
import net.frozenblock.wilderwild.registry.WWBiomeSelectors;
import net.frozenblock.wilderwild.registry.WWBiomes;
import net.frozenblock.wilderwild.registry.WWBlockSoundSets;
import net.frozenblock.wilderwild.registry.WWBlockStateProviders;
import net.frozenblock.wilderwild.registry.WWConfigPredicates;
import net.frozenblock.wilderwild.registry.WWDamageTypes;
import net.frozenblock.wilderwild.registry.WWEnchantments;
import net.frozenblock.wilderwild.registry.WWMusicPitchProviders;
import net.frozenblock.wilderwild.registry.WWSuffocationTypes;
import net.frozenblock.wilderwild.registry.WWTimelines;
import net.frozenblock.wilderwild.registry.WWTrialSpawnerConfigs;
import net.frozenblock.wilderwild.registry.WWTrimMaterials;
import net.frozenblock.wilderwild.registry.WWVariantSpawnInjections;
import net.frozenblock.wilderwild.registry.WWWaterLikeTypes;
import net.frozenblock.wilderwild.registry.WilderWildRegistries;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class WWDataGenerator implements DataGeneratorEntrypoint {

	@Override
	public void onInitializeDataGenerator(FabricDataGenerator dataGenerator) {
		FeatureFlagApi.rebuild();

		final FabricDataGenerator.Pack pack = dataGenerator.createPack();

		// ASSETS
		pack.addProvider(WWModelProvider::new);

		// DATA
		// When adding a registry to generate, don't forget this!
		pack.addProvider(WWRegistryProvider::new);

		pack.addProvider(WWBlockLootProvider::new);
		pack.addProvider(WWBlockInteractionLootProvider::new);
		pack.addProvider(WWBiomeTagsProvider::new);
		pack.addProvider(WWBlockTagsProvider::new);
		pack.addProvider(WWBlockSoundSetTagsProvider::new);
		pack.addProvider((output, registries) -> SubPackProvider.of("snowlogging", output, registries, WWEmbeddingTagsProviders.Snowlogging::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("extra_waterlogging", output, registries, WWEmbeddingTagsProviders.ExtraWaterlogging::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("mesoglea_logging", output, registries, WWEmbeddingTagsProviders.MesogleaLogging::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("bound_entity_sounds", output, registries, WWSoundBindingTagsProviders.BoundEntitySounds::new));
		pack.addProvider(WWFluidTagsProvider::new);
		pack.addProvider(WWDamageTypeTagsProvider::new);
		pack.addProvider(WWItemTagsProvider::new);
		pack.addProvider(WWEnchantmentTagsProvider::new);
		pack.addProvider(WWEntityTypeTagsProvider::new);
		pack.addProvider(WWGameEventTagsProvider::new);
		pack.addProvider(WWSoundEventTagsProvider::new);
		pack.addProvider(WWVillagerTradesTagsProvider::new);
		pack.addProvider(WWFeatureTagsProvider::new);
		pack.addProvider(WWPlacedFeatureTagsProvider::new);
		pack.addProvider(WWStructureTagsProvider::new);
		pack.addProvider(WWTimelineTagsProvider::new);
		pack.addProvider(WWEntityLootProvider::new);
		pack.addProvider(WWRecipeProvider::new);
		pack.addProvider(WWColoredRecipeProvider::new);
		pack.addProvider(WWWoodSetRecipeProvider::new);
		pack.addProvider(WWFoodRecipeProvider::new);
		pack.addProvider(WWBrewingRecipeProvider::new);
		pack.addProvider(WWAdvancementProvider::new);
		pack.addProvider(WWContextIntProviderProvider::new);

		// FROZENLIB FORMATS
		pack.addProvider((output, registries) -> SubPackProvider.of("mesoglea_logging", output, registries, WWEmbedFamilyProviders.MesogleaLogging::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("mesoglea_logging", output, registries, WWBlockShapeProviders.MesogleaLogging::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("snowlogging", output, registries, WWEmbedFamilyProviders.Snowlogging::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("waterlogged_freezing", output, registries, WWEmbedFamilyProviders.WaterloggedFreezing::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("sandstone_overlays", output, registries, WWBlockOverlayProviders.SandstoneOverlays::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("snow_overlays", output, registries, WWBlockOverlayProviders.SnowOverlays::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("underwater_muffling", output, registries, WWAudioFilterProviders.UnderwaterMuffling::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("underwater_muffling_listener", output, registries, WWAudioFilterProviders.UnderwaterMufflingListener::new));
		pack.addProvider((output, registries) -> SubPackProvider.of("bound_entity_sounds", output, registries, WWSoundBindingProviders.BoundEntitySounds::new));
		pack.addProvider(WWBlockOutlineProvider::new);

		// WILDER AQUATIC
		final FabricDataGenerator.Pack wilderAquaticPack = dataGenerator.createBuiltinPack(
			WWConstants.id("wilder_aquatic"),
			"datapacks/wilder_aquatic"
		);

		// DATA
		wilderAquaticPack.addProvider(WARegistryProvider::new);

		wilderAquaticPack.addProvider(WAAdvancementProvider::new);
		wilderAquaticPack.addProvider(WARecipeProvider::new);
		wilderAquaticPack.addProvider(WAShearingLootProvider::new);
		wilderAquaticPack.addProvider(WABlockLootProvider::new);
		wilderAquaticPack.addProvider(WAEntityLootProvider::new);
		wilderAquaticPack.addProvider(WAEquipmentLootProvider::new);
		wilderAquaticPack.addProvider(WAEnchantmentTagsProvider::new);
		wilderAquaticPack.addProvider(WABiomeTagsProvider::new);
		wilderAquaticPack.addProvider(WABlockTagsProvider::new);
		wilderAquaticPack.addProvider(WAItemTagsProvider::new);
		wilderAquaticPack.addProvider(WAEntityTypeTagsProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		WWConstants.logWithModId("Generating dynamic registries for", WWConstants.UNSTABLE_LOGGING);

		registryBuilder.add(Registries.DAMAGE_TYPE, WWDamageTypes::bootstrap);
		registryBuilder.add(Registries.FEATURE, WWFeatureBootstrap::bootstrapConfigured);
		registryBuilder.add(Registries.PLACED_FEATURE, WWFeatureBootstrap::bootstrapPlaced);
		registryBuilder.add(Registries.BIOME, WWBiomes::bootstrap);
		registryBuilder.add(Registries.NOISE, WWNoises::bootstrap);
		registryBuilder.add(Registries.MATERIAL_RULE, WWMaterialRules::bootstrapRules);
		registryBuilder.add(Registries.MATERIAL_CONDITION, WWMaterialConditions::bootstrap);
		registryBuilder.add(Registries.VILLAGER_TRADE, WWVillagerTrades::bootstrap);
		registryBuilder.add(Registries.TRIAL_SPAWNER_CONFIG, WWTrialSpawnerConfigs::bootstrap);
		registryBuilder.add(Registries.TRIM_MATERIAL, WWTrimMaterials::bootstrap);
		registryBuilder.add(Registries.TIMELINE, WWTimelines::bootstrap);
		registryBuilder.add(Registries.TEMPLATE_POOL, WWAbandonedCampStructurePools::bootstrap);
		registryBuilder.add(Registries.STRUCTURE, WWStructures::bootstrap);
		registryBuilder.add(Registries.BLOCK_STATE_PROVIDER, WWBlockStateProviders::bootstrap);
		registryBuilder.add(Registries.BLOCK_SOUND_SET, WWBlockSoundSets::bootstrap);
		registryBuilder.add(Registries.DISPENSE_BEHAVIOR, WWDispenseBehaviors::bootstrap);
		registryBuilder.add(Registries.ENCHANTMENT, WWEnchantments::bootstrap);

		// FrozenLib Registries
		registryBuilder.add(FrozenLibRegistries.CONFIG_PREDICATE, WWConfigPredicates::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BLOCK_SOUND_SET_OVERRIDE, WWBlockSoundSetOverrides::bootstrap);
		registryBuilder.add(FrozenLibRegistries.CLIP_GROUP, WWClipGroups::bootstrap);
		registryBuilder.add(FrozenLibRegistries.WATER_LIKE_TYPE, WWWaterLikeTypes::bootstrap);
		registryBuilder.add(FrozenLibRegistries.STRUCTURE_MUSIC, WWStructureMusic::bootstrap);
		registryBuilder.add(FrozenLibRegistries.MATERIAL_RULE_ADDITION, WWMaterialRules::bootstrapAdditions);
		registryBuilder.add(FrozenLibRegistries.PLAYER_DAMAGE_TYPE_SOUND, WWPlayerDamageTypeSounds::bootstrap);
		registryBuilder.add(FrozenLibRegistries.STRUCTURE_PROCESSOR_LIST_ADDITION, WWStructureProcessorListAdditions::bootstrap);
		registryBuilder.add(FrozenLibRegistries.VARIANT_SPAWN_INJECTION, WWVariantSpawnInjections::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_SELECTOR, WWBiomeSelectors::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_MODIFICATION, WWAquaticFeatureModifications::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_MODIFICATION, WWCaveFeatureModifications::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_MODIFICATION, WWFlowerFeatureModifications::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_MODIFICATION, WWTreeFeatureModifications::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_MODIFICATION, WWVegetationFeatureModifications::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_MODIFICATION, WWMiscFeatureModifications::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_MODIFICATION, WWMobSpawnModifications::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_MODIFICATION, WWEnvironmentAttributeModifications::bootstrap);
		registryBuilder.add(FrozenLibRegistries.BIOME_MODIFICATION, WWBiomeColorModifications::bootstrap);
		registryBuilder.add(FrozenLibRegistries.MUSIC_PITCH_PROVIDER, WWMusicPitchProviders::bootstrap);
		registryBuilder.add(FrozenLibRegistries.SUFFOCATION_TYPE, WWSuffocationTypes::bootstrap);

		// Wilder Wild Registries
		registryBuilder.add(WilderWildRegistries.FIREFLY_VARIANT, FireflyVariants::bootstrap);
		registryBuilder.add(WilderWildRegistries.BUTTERFLY_VARIANT, ButterflyVariants::bootstrap);
		registryBuilder.add(WilderWildRegistries.JELLYFISH_VARIANT, JellyfishVariants::bootstrap);
		registryBuilder.add(WilderWildRegistries.CRAB_VARIANT, CrabVariants::bootstrap);
		registryBuilder.add(WilderWildRegistries.MOOBLOOM_VARIANT, MoobloomVariants::bootstrap);
		registryBuilder.add(WilderWildRegistries.SUNKEN_VARIANT, SunkenVariants::bootstrap);
		registryBuilder.add(WilderWildRegistries.TERMITE_BLOCK_BEHAVIOR, TermiteBlockBehaviors::bootstrap);
		registryBuilder.add(WilderWildRegistries.FALLING_LEAF, FallingLeafDatas::bootstrap);
	}

	@Override
	public String getEffectiveModId() {
		return WWConstants.MOD_ID;
	}
}
