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

package net.frozenblock.wilderwild.mixin;

import java.util.List;
import java.util.Set;
import net.frozenblock.lib.FrozenLibEarlyConstants;
import net.frozenblock.wilderwild.config.WWMixinsConfig;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

@ApiStatus.Internal
public final class WilderWildMixinPlugin implements IMixinConfigPlugin {
	private WWMixinsConfig mixinsConfig;

	@Override
	public void onLoad(String mixinPackage) {
		this.mixinsConfig = WWMixinsConfig.get();
	}

	@Override
	@Nullable
	public String getRefMapperConfig() {
		return null;
	}

	@Override
	public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
		if (mixinClassName.contains(".datagen.")) return FrozenLibEarlyConstants.IS_DATAGEN;

		// COMMON
		// BLOCK
		if (mixinClassName.contains("mixin.block.cactus.")) return this.mixinsConfig.block_cactus;
		if (mixinClassName.contains("mixin.block.chest.")) return this.mixinsConfig.block_chest;
		if (mixinClassName.contains("mixin.block.fire.")) return this.mixinsConfig.block_fire;
		if (mixinClassName.contains("mixin.block.frozen_vegetation.")) return this.mixinsConfig.block_frozen_vegetation;
		if (mixinClassName.contains("mixin.block.ice.")) return this.mixinsConfig.block_ice;
		if (mixinClassName.contains("mixin.block.lava.")) return this.mixinsConfig.block_lava;
		if (mixinClassName.contains("mixin.block.leaves.")) return this.mixinsConfig.block_leaves;
		if (mixinClassName.contains("mixin.block.mesoglea.")) return this.mixinsConfig.block_mesoglea;
		if (mixinClassName.contains("mixin.block.moss.")) return this.mixinsConfig.block_moss;
		if (mixinClassName.contains("mixin.block.mycelium.")) return this.mixinsConfig.block_mycelium;
		if (mixinClassName.contains("mixin.block.ocean.")) return this.mixinsConfig.block_ocean;
		if (mixinClassName.contains("mixin.block.sculk_sensor.")) return this.mixinsConfig.block_sculk_sensor;
		if (mixinClassName.contains("mixin.block.sculk_shrieker.")) return this.mixinsConfig.block_sculk_shrieker;
		if (mixinClassName.contains("mixin.block.sculk_spread.")) return this.mixinsConfig.block_sculk_spread;
		if (mixinClassName.contains("mixin.block.sound.")) return this.mixinsConfig.block_sound;
		if (mixinClassName.contains("mixin.block.spawner.")) return this.mixinsConfig.block_spawner;
		if (mixinClassName.contains("mixin.block.termite.")) return this.mixinsConfig.block_termite;
		// DATAFIX
		if (mixinClassName.contains("mixin.datafix.boat.")) return this.mixinsConfig.datafix_boat;
		// ENTITY
		if (mixinClassName.contains("mixin.entity.allay.")) return this.mixinsConfig.entity_allay;
		if (mixinClassName.contains("mixin.entity.aquatic_movement_fix.")) return this.mixinsConfig.entity_aquatic_movement_fix;
		if (mixinClassName.contains("mixin.entity.crab.")) return this.mixinsConfig.entity_crab;
		if (mixinClassName.contains("mixin.entity.easter_egg.")) return this.mixinsConfig.entity_easter_egg;
		if (mixinClassName.contains("mixin.entity.firefly.")) return this.mixinsConfig.entity_firefly;
		if (mixinClassName.contains("mixin.entity.lightning_bolt.")) return this.mixinsConfig.entity_lightning_bolt;
		if (mixinClassName.contains("mixin.entity.penguin.")) return this.mixinsConfig.entity_penguin;
		if (mixinClassName.contains("mixin.entity.slime.")) return this.mixinsConfig.entity_slime;
		if (mixinClassName.contains("mixin.entity.sunken.")) return this.mixinsConfig.entity_sunken;
		if (mixinClassName.contains("mixin.entity.tumbleweed.")) return this.mixinsConfig.entity_tumbleweed;
		if (mixinClassName.contains("mixin.entity.turtle.")) return this.mixinsConfig.entity_turtle;
		if (mixinClassName.contains("mixin.entity.unpassable_rail.")) return this.mixinsConfig.entity_unpassable_rail;
		if (mixinClassName.contains("mixin.entity.warden.")) return this.mixinsConfig.entity_warden;
		// ITEM
		if (mixinClassName.contains("mixin.item.brush.")) return this.mixinsConfig.item_brush;
		if (mixinClassName.contains("mixin.item.crossbow.")) return this.mixinsConfig.item_crossbow;
		if (mixinClassName.contains("mixin.item.instrument.")) return this.mixinsConfig.item_instrument;
		if (mixinClassName.contains("mixin.item.trim.")) return this.mixinsConfig.item_trim;
		// LEVELGEN
		if (mixinClassName.contains("mixin.levelgen.biome.")) return this.mixinsConfig.levelgen_biome;
		if (mixinClassName.contains("mixin.levelgen.structure.")) return this.mixinsConfig.levelgen_structure;
		if (mixinClassName.contains("mixin.levelgen.tree.")) return this.mixinsConfig.levelgen_tree;
		// PROJECTILE
		if (mixinClassName.contains("mixin.projectile.arrow.")) return this.mixinsConfig.projectile_arrow;
		if (mixinClassName.contains("mixin.projectile.harpoon.")) return this.mixinsConfig.projectile_harpoon;
		if (mixinClassName.contains("mixin.projectile.thrown.")) return this.mixinsConfig.projectile_thrown;
		// SNOWLOGGING
		if (mixinClassName.contains("mixin.snowlogging.")) return this.mixinsConfig.snowlogging && !FrozenLibEarlyConstants.IS_DATAGEN;
		// TRAILIER TALES
		if (mixinClassName.contains("mixin.trailiertales.")) return this.mixinsConfig.trailiertales;
		// WIND
		if (mixinClassName.contains("mixin.wind.entity.")) return this.mixinsConfig.wind_entity;

		// CLIENT
		// SODIUM
		if (mixinClassName.contains(".sodium.")) return this.mixinsConfig.client_sodium && FrozenLibEarlyConstants.HAS_SODIUM;
		// BLOCK
		if (mixinClassName.contains("mixin.client.block.block_break.")) return this.mixinsConfig.client_block_block_break;
		if (mixinClassName.contains("mixin.client.block.ice.")) return this.mixinsConfig.client_block_ice;
		if (mixinClassName.contains("mixin.client.block.mesoglea.")) return this.mixinsConfig.client_block_mesoglea;
		if (mixinClassName.contains("mixin.client.block.sculk_shrieker.")) return this.mixinsConfig.client_block_sculk_shrieker;
		// ENTITY
		if (mixinClassName.contains("mixin.client.entity.allay.")) return this.mixinsConfig.client_entity_allay;
		if (mixinClassName.contains("mixin.client.entity.aquatic_movement_fix.")) return this.mixinsConfig.client_entity_aquatic_movement_fix;
		if (mixinClassName.contains("mixin.client.entity.easter_egg.")) return this.mixinsConfig.client_entity_easter_egg;
		if (mixinClassName.contains("mixin.client.entity.equipment.")) return this.mixinsConfig.client_entity_equipment;
		if (mixinClassName.contains("mixin.client.entity.frog.")) return this.mixinsConfig.client_entity_frog;
		if (mixinClassName.contains("mixin.client.entity.sunken.")) return this.mixinsConfig.client_entity_sunken;
		if (mixinClassName.contains("mixin.client.entity.warden.")) return this.mixinsConfig.client_entity_warden;
		// ITEM
		if (mixinClassName.contains("mixin.client.item.brush.")) return this.mixinsConfig.client_item_brush;
		if (mixinClassName.contains("mixin.client.item.crossbow.")) return this.mixinsConfig.client_item_crossbow;
		// PROJECTILE
		if (mixinClassName.contains("mixin.client.projectile.harpoon.")) return this.mixinsConfig.client_projectile_harpoon;
		// SNOWLOGGING
		if (mixinClassName.contains("mixin.client.snowlogging.")) return this.mixinsConfig.client_snowlogging;
		// WIND
		if (mixinClassName.contains("mixin.client.wind.cloud.")) return this.mixinsConfig.client_wind_cloud;
		if (mixinClassName.contains("mixin.client.wind.particle.")) return this.mixinsConfig.client_wind_particle;

		return true;
	}

	@Override
	public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

	@Override
	@Nullable
	public List<String> getMixins() {
		return null;
	}

	@Override
	public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

	@Override
	public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
