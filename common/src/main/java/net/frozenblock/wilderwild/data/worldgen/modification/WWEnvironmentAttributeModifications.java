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

package net.frozenblock.wilderwild.data.worldgen.modification;

import java.util.List;
import java.util.Optional;
import lombok.experimental.UtilityClass;
import net.frozenblock.lib.config.v2.entry.ConfigEntry;
import net.frozenblock.lib.config.v2.entry.predicates.ConfigPredicate;
import net.frozenblock.lib.levelgen.biome.api.modifications.ModificationPhase;
import net.frozenblock.lib.levelgen.biome.api.modifications.data.BiomeModification;
import net.frozenblock.lib.levelgen.biome.api.modifications.data.EnvironmentAttributeModification;
import net.frozenblock.lib.levelgen.biome.api.modifications.data.selector.BiomeSelector;
import net.frozenblock.lib.platform.api.registry.DeferredHolder;
import net.frozenblock.lib.registry.FrozenLibRegistries;
import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.config.WWAmbienceAndMiscConfig;
import net.frozenblock.wilderwild.registry.WWBiomes;
import net.frozenblock.wilderwild.registry.WWSoundEvents;
import net.frozenblock.wilderwild.tag.WWBiomeTags;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ARGB;
import net.minecraft.world.attribute.AmbientAdditionsSettings;
import net.minecraft.world.attribute.AmbientMoodSettings;
import net.minecraft.world.attribute.AmbientParticle;
import net.minecraft.world.attribute.AmbientSounds;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
@UtilityClass
public final class WWEnvironmentAttributeModifications {

	public static void bootstrap(BootstrapContext<BiomeModification> context) {
		// FOG
		registerBlackFog(context, Biomes.DEEP_DARK, WWAmbienceAndMiscConfig.DEEP_DARK_FOG);
		registerBlackFog(context, Biomes.DRIPSTONE_CAVES, WWAmbienceAndMiscConfig.DRIPSTONE_CAVES_FOG);
		registerBlackFog(context, Biomes.LUSH_CAVES, WWAmbienceAndMiscConfig.LUSH_CAVES_FOG);
		registerBlackFog(context, Biomes.SULFUR_CAVES, WWAmbienceAndMiscConfig.SULFUR_CAVES_FOG);
		registerBlackFog(context, Biomes.ICE_CAVES, WWAmbienceAndMiscConfig.ICE_CAVES_FOG);
		registerBlackFog(context, WWBiomes.MESOGLEA_CAVES, WWAmbienceAndMiscConfig.MESOGLEA_CAVES_FOG);
		registerBlackFog(context, WWBiomes.MAGMATIC_CAVES, WWAmbienceAndMiscConfig.MAGMATIC_CAVES_FOG);

		// PARTICLES
		registerAmbientParticles(
			context,
			WWBiomes.MAGMATIC_CAVES,
			List.of(new AmbientParticle(ParticleTypes.LARGE_SMOKE, 0.00123F)),
			WWAmbienceAndMiscConfig.MAGMATIC_CAVES_PARTICLES
		);

		// AMBIENCE
		registerAmbience(
			context,
			Biomes.DEEP_DARK,
			WWSoundEvents.AMBIENT_DEEP_DARK_LOOP,
			WWSoundEvents.AMBIENT_DEEP_DARK_ADDITIONS,
			0.005D,
			WWAmbienceAndMiscConfig.DEEP_DARK_AMBIENCE
		);
		registerAmbience(
			context,
			Biomes.DRIPSTONE_CAVES,
			WWSoundEvents.AMBIENT_DRIPSTONE_CAVES_LOOP,
			WWSoundEvents.AMBIENT_DRIPSTONE_CAVES_ADDITIONS,
			0.01D,
			WWAmbienceAndMiscConfig.DRIPSTONE_CAVES_AMBIENCE
		);
		registerAmbience(
			context,
			Biomes.LUSH_CAVES,
			WWSoundEvents.AMBIENT_LUSH_CAVES_LOOP,
			WWSoundEvents.AMBIENT_LUSH_CAVES_ADDITIONS,
			0.01D,
			WWAmbienceAndMiscConfig.LUSH_CAVES_AMBIENCE
		);
		registerAmbience(
			context,
			Biomes.SULFUR_CAVES,
			WWSoundEvents.AMBIENT_SULFUR_CAVES_LOOP,
			WWSoundEvents.AMBIENT_SULFUR_CAVES_ADDITIONS,
			0.015D,
			WWAmbienceAndMiscConfig.SULFUR_CAVES_AMBIENCE
		);
		registerAmbience(
			context,
			Biomes.ICE_CAVES,
			WWSoundEvents.AMBIENT_ICE_CAVES_LOOP,
			WWSoundEvents.AMBIENT_ICE_CAVES_ADDITIONS,
			0.003D,
			WWAmbienceAndMiscConfig.ICE_CAVES_AMBIENCE
		);
		registerAmbience(
			context,
			WWBiomes.MESOGLEA_CAVES,
			WWSoundEvents.AMBIENT_MESOGLEA_CAVES_LOOP,
			WWSoundEvents.AMBIENT_MESOGLEA_CAVES_ADDITIONS,
			0.005D,
			WWAmbienceAndMiscConfig.MESOGLEA_CAVES_AMBIENCE
		);
		registerAmbience(
			context,
			WWBiomes.MAGMATIC_CAVES,
			WWSoundEvents.AMBIENT_MAGMATIC_CAVES_LOOP,
			WWSoundEvents.AMBIENT_MAGMATIC_CAVES_ADDITIONS,
			0.005D,
			WWAmbienceAndMiscConfig.MAGMATIC_CAVES_AMBIENCE
		);

		// MUSIC
		registerMusic(
			context,
			"forest",
			WWBiomeTags.HAS_FOREST_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_FORESTS,
			WWAmbienceAndMiscConfig.WILDER_FOREST_MUSIC
		);
		registerMusic(
			context,
			"flower_forest",
			WWBiomeTags.HAS_FLOWER_FOREST_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_FLOWER_FORESTS,
			WWAmbienceAndMiscConfig.WILDER_FOREST_MUSIC
		);
		registerMusic(
			context,
			"dappled_forest",
			WWBiomeTags.HAS_DAPPLED_FOREST_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_DAPPLED_FORESTS,
			WWAmbienceAndMiscConfig.WILDER_DAPPLED_FOREST_MUSIC
		);
		registerMusic(
			context,
			"lush_caves",
			WWBiomeTags.HAS_LUSH_CAVES_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_LUSH_CAVES,
			WWAmbienceAndMiscConfig.WILDER_LUSH_CAVES_MUSIC
		);
		registerMusic(
			context,
			"dripstone_caves",
			WWBiomeTags.HAS_DRIPSTONE_CAVES_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_DRIPSTONE_CAVES,
			WWAmbienceAndMiscConfig.WILDER_DRIPSTONE_CAVES_MUSIC
		);
		registerMusic(
			context,
			"ice_caves",
			WWBiomeTags.HAS_ICE_CAVES_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_ICE_CAVES,
			WWAmbienceAndMiscConfig.WILDER_ICE_CAVES_MUSIC
		);
		registerMusic(
			context,
			"cherry_grove",
			WWBiomeTags.HAS_CHERRY_GROVE_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_CHERRY_GROVES,
			WWAmbienceAndMiscConfig.WILDER_CHERRY_GROVE_MUSIC
		);
		registerMusic(
			context,
			"taiga",
			WWBiomeTags.HAS_TAIGA_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_TAIGAS,
			WWAmbienceAndMiscConfig.WILDER_TAIGA_MUSIC
		);
		registerMusic(
			context,
			"old_growth_taiga",
			WWBiomeTags.HAS_OLD_GROWTH_TAIGA_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_OLD_GROWTH_TAIGAS,
			WWAmbienceAndMiscConfig.WILDER_TAIGA_MUSIC
		);
		registerMusic(
			context,
			"grove",
			WWBiomeTags.HAS_GROVE_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_GROVES,
			WWAmbienceAndMiscConfig.WILDER_GROVE_MUSIC
		);
		registerMusic(
			context,
			"jungle",
			WWBiomeTags.HAS_JUNGLE_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_JUNGLES,
			WWAmbienceAndMiscConfig.WILDER_JUNGLE_MUSIC
		);
		registerMusic(
			context,
			"bamboo_jungle",
			WWBiomeTags.HAS_BAMBOO_JUNGLE_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_BAMBOO_JUNGLES,
			WWAmbienceAndMiscConfig.WILDER_JUNGLE_MUSIC
		);
		registerMusic(
			context,
			"sparse_jungle",
			WWBiomeTags.HAS_SPARSE_JUNGLE_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_SPARSE_JUNGLES,
			WWAmbienceAndMiscConfig.WILDER_JUNGLE_MUSIC
		);
		registerMusic(
			context,
			"badlands",
			WWBiomeTags.HAS_BADLANDS_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_BADLANDS,
			WWAmbienceAndMiscConfig.WILDER_BADLANDS_MUSIC
		);
		registerMusic(
			context,
			"desert",
			WWBiomeTags.HAS_DESERT_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_DESERTS,
			WWAmbienceAndMiscConfig.WILDER_DESERT_MUSIC
		);
		registerMusic(
			context,
			"snowy",
			WWBiomeTags.HAS_SNOWY_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_SNOWY,
			WWAmbienceAndMiscConfig.WILDER_SNOWY_MUSIC
		);
		registerMusic(
			context,
			"ocean",
			WWBiomeTags.HAS_OCEAN_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_OCEANS,
			WWAmbienceAndMiscConfig.WILDER_OCEAN_MUSIC,
			true
		);
		registerMusic(
			context,
			"frozen_ocean",
			WWBiomeTags.HAS_FROZEN_OCEAN_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_FROZEN_OCEANS,
			WWAmbienceAndMiscConfig.WILDER_OCEAN_MUSIC,
			true
		);
		registerMusic(
			context,
			"warm_ocean",
			WWBiomeTags.HAS_WARM_OCEAN_MUSIC,
			WWSoundEvents.MUSIC_BIOME_WILDER_WARM_OCEANS,
			WWAmbienceAndMiscConfig.WILDER_OCEAN_MUSIC,
			true
		);
		registerMusic(
			context,
			"maple_forest",
			WWBiomeTags.HAS_MAPLE_FOREST_MUSIC,
			WWSoundEvents.MUSIC_BIOME_MAPLE_FOREST,
			ConfigPredicate.alwaysTrue()
		);
		registerMusic(
			context,
			"dying_forest",
			WWBiomeTags.HAS_DYING_FOREST_MUSIC,
			WWSoundEvents.MUSIC_BIOME_DYING_FOREST,
			ConfigPredicate.alwaysTrue()
		);
		registerMusic(
			context,
			"snowy_dying_forest",
			WWBiomeTags.HAS_SNOWY_DYING_FOREST_MUSIC,
			WWSoundEvents.MUSIC_BIOME_SNOWY_DYING_FOREST,
			ConfigPredicate.alwaysTrue()
		);
		registerMusic(
			context,
			"mesoglea_caves",
			WWBiomeTags.HAS_MESOGLEA_CAVES_MUSIC,
			WWSoundEvents.MUSIC_BIOME_MESOGLEA_CAVES,
			ConfigPredicate.alwaysTrue()
		);
		registerMusic(
			context,
			"magmatic_caves",
			WWBiomeTags.HAS_MAGMATIC_CAVES_MUSIC,
			WWSoundEvents.MUSIC_BIOME_MAGMATIC_CAVES,
			ConfigPredicate.alwaysTrue()
		);
	}

	private static void registerAmbientParticles(
		BootstrapContext<BiomeModification> context,
		ResourceKey<Biome> biome,
		List<AmbientParticle> ambientParticles,
		ConfigEntry<Boolean> entry
	) {
		context.register(
			// TODO: helper methods in BiomeModification
			createKey("ambient_particles/" + biome.identifier().getPath()),
			EnvironmentAttributeModification.forAddition(
				Holder.direct(
					BiomeSelector.allOf(
						BiomeSelector.configPredicate(entry.equalTo(true).asHolder()),
						BiomeSelector.inBiome(context, biome)
					)
				),
				ModificationPhase.REPLACEMENTS,
				EnvironmentAttributeMap.builder().set(EnvironmentAttributes.AMBIENT_PARTICLES, ambientParticles).build()
			)
		);
	}

	private static void registerBlackFog(
		BootstrapContext<BiomeModification> context,
		ResourceKey<Biome> biome,
		ConfigEntry<Boolean> entry
	) {
		context.register(
			// TODO: helper methods in BiomeModification
			createKey("fog/" + biome.identifier().getPath()),
			EnvironmentAttributeModification.forAddition(
				Holder.direct(
					BiomeSelector.allOf(
						BiomeSelector.configPredicate(entry.equalTo(true).asHolder()),
						BiomeSelector.inBiome(context, biome)
					)
				),
				ModificationPhase.REPLACEMENTS,
				EnvironmentAttributeMap.builder().set(EnvironmentAttributes.FOG_COLOR, ARGB.vector3fFromRGB24(0)).build()
			)
		);
	}

	private static void registerAmbience(
		BootstrapContext<BiomeModification> context,
		ResourceKey<Biome> biome,
		DeferredHolder<SoundEvent, SoundEvent> loop,
		DeferredHolder<SoundEvent, SoundEvent> additions,
		double additionsChance,
		ConfigEntry<Boolean> entry
	) {
		context.register(
			// TODO: helper methods in BiomeModification
			createKey("ambience/" + biome.identifier().getPath()),
			EnvironmentAttributeModification.forAddition(
				Holder.direct(
					BiomeSelector.allOf(
						BiomeSelector.configPredicate(entry.equalTo(true).asHolder()),
						BiomeSelector.inBiome(context, biome)
					)
				),
				ModificationPhase.REPLACEMENTS,
				EnvironmentAttributeMap.builder().set(
					EnvironmentAttributes.AMBIENT_SOUNDS,
					new AmbientSounds(
						Optional.of(loop.asHolder()),
						Optional.of(AmbientMoodSettings.LEGACY_CAVE_SETTINGS),
						List.of(new AmbientAdditionsSettings(additions.asHolder(), additionsChance))
					)
				).build()
			)
		);
	}

	private static void registerMusic(
		BootstrapContext<BiomeModification> context,
		String name,
		TagKey<Biome> biomes,
		DeferredHolder<SoundEvent, SoundEvent> music,
		ConfigPredicate mergeWhen,
		boolean hasUnderWater
	) {
		BackgroundMusic backgroundMusic = new BackgroundMusic(music.asHolder());
		if (hasUnderWater) backgroundMusic = backgroundMusic.withUnderwater(Musics.UNDER_WATER);

		context.register(
			// TODO: helper methods in BiomeModification
			createKey("music/" + name),
			EnvironmentAttributeModification.forAddition(
				Holder.direct(
					BiomeSelector.allOf(
						BiomeSelector.configPredicate(mergeWhen),
						BiomeSelector.inBiomeTag(context, biomes)
					)
				),
				ModificationPhase.REPLACEMENTS,
				EnvironmentAttributeMap.builder().set(EnvironmentAttributes.BACKGROUND_MUSIC, backgroundMusic).build()
			)
		);
	}

	private static void registerMusic(
		BootstrapContext<BiomeModification> context,
		String name,
		TagKey<Biome> biomes,
		DeferredHolder<SoundEvent, SoundEvent> music,
		ConfigPredicate mergeWhen
	) {
		registerMusic(context, name, biomes, music, mergeWhen, false);
	}

	private static void registerMusic(
		BootstrapContext<BiomeModification> context,
		String name,
		TagKey<Biome> biomes,
		DeferredHolder<SoundEvent, SoundEvent> music,
		ConfigEntry<Boolean> entry,
		boolean hasUnderWater
	) {
		registerMusic(context, name, biomes, music, entry.equalTo(true), hasUnderWater);
	}

	private static void registerMusic(
		BootstrapContext<BiomeModification> context,
		String name,
		TagKey<Biome> biomes,
		DeferredHolder<SoundEvent, SoundEvent> music,
		ConfigEntry<Boolean> entry
	) {
		registerMusic(context, name, biomes, music, entry, false);
	}

	private static ResourceKey<BiomeModification> createKey(String name) {
		return ResourceKey.create(FrozenLibRegistries.BIOME_MODIFICATION, WWConstants.id("environment_attribute/" + name));
	}
}
