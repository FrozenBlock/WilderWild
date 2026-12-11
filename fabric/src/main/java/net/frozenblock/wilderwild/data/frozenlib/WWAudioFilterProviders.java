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

import com.mojang.datafixers.util.Either;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.frozenblock.lib.data.api.AudioFilterProvider;
import net.frozenblock.lib.sound.api.filter.AudioFilter;
import net.frozenblock.lib.sound.api.filter.AudioFilterFile;
import net.frozenblock.lib.sound.api.filter.FilterCondition;
import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.registry.WWSoundEvents;
import net.frozenblock.wilderwild.registry.WWWaterLikeTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.ExtraCodecs;

public final class WWAudioFilterProviders {
	private static final String MEDIUM = "medium";

	public static final class UnderwaterMuffling extends Muffling {
		public UnderwaterMuffling(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries, AudioFilterFile.TestedAt.EITHER);
		}
	}

	public static final class UnderwaterMufflingListener extends Muffling {
		public UnderwaterMufflingListener(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries, AudioFilterFile.TestedAt.LISTENER);
		}
	}

	private abstract static class Muffling extends AudioFilterProvider {
		private final AudioFilterFile.TestedAt testedAt;

		protected Muffling(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries, AudioFilterFile.TestedAt testedAt) {
			super(output, registries);
			this.testedAt = testedAt;
		}

		@Override
		protected void generate(HolderLookup.Provider registries, BiConsumer<Identifier, AudioFilterFile> files) {
			final List<ExtraCodecs.TagOrElementLocation> except = List.of(
				sound(SoundEvents.AMBIENT_UNDERWATER_ENTER.location()),
				sound(SoundEvents.AMBIENT_UNDERWATER_EXIT.location()),
				sound(WWSoundEvents.AMBIENT_MESOGLEA_ENTER.getId()),
				sound(WWSoundEvents.AMBIENT_MESOGLEA_EXIT.getId())
			);

			files.accept(Identifier.withDefaultNamespace("water"), this.muffling(
				0,
				new FilterCondition.FluidIs(Either.left(FluidTags.WATER)),
				except,
				new AudioFilter(0.8F, 1F, 0.02F)
			));
			files.accept(WWConstants.id("mesoglea"), this.muffling(
				10,
				new FilterCondition.WaterLikeIs(WWWaterLikeTypes.MESOGLEA),
				except,
				new AudioFilter(0.6F, 1F, 0.008F)
			));
		}

		private AudioFilterFile muffling(int priority, FilterCondition condition, List<ExtraCodecs.TagOrElementLocation> except, AudioFilter gains) {
			return new AudioFilterFile(
				MEDIUM, priority, condition, this.testedAt, AudioFilterFile.ALL_CATEGORIES, except, gains, 5, 8
			);
		}

		private static ExtraCodecs.TagOrElementLocation sound(Identifier id) {
			return new ExtraCodecs.TagOrElementLocation(id, false);
		}
	}

	private WWAudioFilterProviders() {}
}
