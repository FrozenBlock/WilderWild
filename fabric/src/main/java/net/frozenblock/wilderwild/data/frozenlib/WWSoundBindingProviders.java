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

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.frozenblock.lib.data.api.SoundBindingProvider;
import net.frozenblock.lib.sound.api.binding.SoundBindingFile;
import net.frozenblock.wilderwild.WWConstants;
import net.frozenblock.wilderwild.references.WWEntityTypeIds;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagEntry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypeIds;

public final class WWSoundBindingProviders {
	public static final List<ResourceKey<EntityType<?>>> BOUND_ENTITIES = List.of(
		EntityTypeIds.ALLAY,
		EntityTypeIds.ARMADILLO,
		EntityTypeIds.ARMOR_STAND,
		EntityTypeIds.AXOLOTL,
		EntityTypeIds.BAT,
		EntityTypeIds.BEE,
		EntityTypeIds.BLAZE,
		EntityTypeIds.BOGGED,
		EntityTypeIds.BREEZE,
		EntityTypeIds.CAMEL,
		EntityTypeIds.CAMEL_HUSK,
		EntityTypeIds.CAT,
		EntityTypeIds.CAVE_SPIDER,
		EntityTypeIds.CHICKEN,
		EntityTypeIds.COD,
		EntityTypeIds.COPPER_GOLEM,
		EntityTypeIds.COW,
		EntityTypeIds.CREAKING,
		EntityTypeIds.CREEPER,
		EntityTypeIds.DOLPHIN,
		EntityTypeIds.DONKEY,
		EntityTypeIds.DROWNED,
		EntityTypeIds.ELDER_GUARDIAN,
		EntityTypeIds.ENDER_DRAGON,
		EntityTypeIds.ENDERMAN,
		EntityTypeIds.ENDERMITE,
		EntityTypeIds.EVOKER,
		EntityTypeIds.FOX,
		EntityTypeIds.FROG,
		EntityTypeIds.FROSTBITE,
		EntityTypeIds.GHAST,
		EntityTypeIds.GIANT,
		EntityTypeIds.GLOW_SQUID,
		EntityTypeIds.GOAT,
		EntityTypeIds.GUARDIAN,
		EntityTypeIds.HAPPY_GHAST,
		EntityTypeIds.HOGLIN,
		EntityTypeIds.HORSE,
		EntityTypeIds.HUSK,
		EntityTypeIds.ILLUSIONER,
		EntityTypeIds.IRON_GOLEM,
		EntityTypeIds.LLAMA,
		EntityTypeIds.MAGMA_CUBE,
		EntityTypeIds.MANNEQUIN,
		EntityTypeIds.MOOSHROOM,
		EntityTypeIds.MULE,
		EntityTypeIds.NAUTILUS,
		EntityTypeIds.OCELOT,
		EntityTypeIds.PANDA,
		EntityTypeIds.PARCHED,
		EntityTypeIds.PARROT,
		EntityTypeIds.PHANTOM,
		EntityTypeIds.PIG,
		EntityTypeIds.PIGLIN,
		EntityTypeIds.PIGLIN_BRUTE,
		EntityTypeIds.PILLAGER,
		EntityTypeIds.PLAYER,
		EntityTypeIds.POLAR_BEAR,
		EntityTypeIds.PUFFERFISH,
		EntityTypeIds.RABBIT,
		EntityTypeIds.RAVAGER,
		EntityTypeIds.SALMON,
		EntityTypeIds.SHEEP,
		EntityTypeIds.SHULKER,
		EntityTypeIds.SILVERFISH,
		EntityTypeIds.SKELETON,
		EntityTypeIds.SKELETON_HORSE,
		EntityTypeIds.SLIME,
		EntityTypeIds.SNIFFER,
		EntityTypeIds.SNOW_GOLEM,
		EntityTypeIds.SPIDER,
		EntityTypeIds.SQUID,
		EntityTypeIds.STRAY,
		EntityTypeIds.STRIDER,
		EntityTypeIds.SULFUR_CUBE,
		EntityTypeIds.TADPOLE,
		EntityTypeIds.TRADER_LLAMA,
		EntityTypeIds.TROPICAL_FISH,
		EntityTypeIds.TURTLE,
		EntityTypeIds.VEX,
		EntityTypeIds.VILLAGER,
		EntityTypeIds.VINDICATOR,
		EntityTypeIds.WANDERING_TRADER,
		EntityTypeIds.WARDEN,
		EntityTypeIds.WITCH,
		EntityTypeIds.WITHER,
		EntityTypeIds.WITHER_SKELETON,
		EntityTypeIds.WOLF,
		EntityTypeIds.ZOGLIN,
		EntityTypeIds.ZOMBIE,
		EntityTypeIds.ZOMBIE_HORSE,
		EntityTypeIds.ZOMBIE_NAUTILUS,
		EntityTypeIds.ZOMBIE_VILLAGER,
		EntityTypeIds.ZOMBIFIED_PIGLIN,
		WWEntityTypeIds.BUTTERFLY,
		WWEntityTypeIds.CRAB,
		WWEntityTypeIds.FIREFLY,
		WWEntityTypeIds.JELLYFISH,
		WWEntityTypeIds.MOOBLOOM,
		WWEntityTypeIds.OSTRICH,
		WWEntityTypeIds.PENGUIN,
		WWEntityTypeIds.SCORCHED,
		WWEntityTypeIds.SUNKEN,
		WWEntityTypeIds.TUMBLEWEED,
		WWEntityTypeIds.ZOMBIE_OSTRICH
	);

	public static final class BoundEntitySounds extends SoundBindingProvider {
		public BoundEntitySounds(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
			super(output, registries);
		}

		@Override
		protected void generate(HolderLookup.Provider registries, BiConsumer<Identifier, SoundBindingFile> files) {
			final List<TagEntry> entities = BOUND_ENTITIES.stream().map(entity -> TagEntry.element(entity.identifier())).toList();
			files.accept(WWConstants.id("bound_entity_sounds"), new SoundBindingFile(entities, List.of()));
		}
	}

	private WWSoundBindingProviders() {}
}
