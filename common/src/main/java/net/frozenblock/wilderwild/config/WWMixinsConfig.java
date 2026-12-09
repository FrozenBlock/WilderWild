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

package net.frozenblock.wilderwild.config;

import blue.endless.jankson.Comment;
import net.frozenblock.lib.config.v1.instance.BasicConfig;
import net.frozenblock.lib.config.v1.instance.json.JsonBasicConfig;
import net.frozenblock.lib.config.v1.instance.json.JsonType;
import net.frozenblock.lib.config.v1.registry.BasicConfigRegistry;
import net.frozenblock.wilderwild.WWPreLoadConstants;
import static net.frozenblock.wilderwild.WWPreLoadConstants.MOD_ID;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class WWMixinsConfig {
	public static final BasicConfig<WWMixinsConfig> INSTANCE = BasicConfigRegistry.register(
		new JsonBasicConfig<>(
			MOD_ID,
			WWMixinsConfig.class,
			WWPreLoadConstants.configPath("mixins", true),
			JsonType.JSON5
		)
	);

	// COMMON
	// BLOCK
	public boolean block_cactus = true;
	public boolean block_chest = true;
	public boolean block_fire = true;
	public boolean block_frozen_vegetation = true;
	public boolean block_ice = true;
	public boolean block_lava = true;
	public boolean block_leaves = true;
	public boolean block_mesoglea = true;
	public boolean block_moss = true;
	public boolean block_mycelium = true;
	public boolean block_ocean = true;
	public boolean block_sculk_sensor = true;
	public boolean block_sculk_shrieker = true;
	public boolean block_sculk_spread = true;
	public boolean block_sound = true;
	public boolean block_spawner = true;
	public boolean block_termite = true;
	// DATAFIX
	public boolean datafix_boat = true;
	// ENTITY
	public boolean entity_allay = true;
	public boolean entity_aquatic_movement_fix = true;
	public boolean entity_crab = true;
	public boolean entity_easter_egg = true;
	public boolean entity_firefly = true;
	public boolean entity_lightning_bolt = true;
	public boolean entity_penguin = true;
	public boolean entity_slime = true;
	public boolean entity_sunken = true;
	public boolean entity_tumbleweed = true;
	public boolean entity_turtle = true;
	public boolean entity_unpassable_rail = true;
	public boolean entity_warden = true;
	// ITEM
	public boolean item_brush = true;
	public boolean item_crossbow = true;
	public boolean item_instrument = true;
	public boolean item_trim = true;
	// LEVELGEN
	public boolean levelgen_biome = true;
	public boolean levelgen_structure = true;
	public boolean levelgen_tree = true;
	// PROJECTILE
	public boolean projectile_arrow = true;
	public boolean projectile_harpoon = true;
	public boolean projectile_thrown = true;
	// SNOWLOGGING
	public boolean snowlogging = true;
	// TRAILIER TALES
	public boolean trailiertales = true;
	// WIND
	public boolean wind_entity = true;

	// CLIENT
	// SODIUM
	@Comment("Only applies if Sodium is installed, otherwise ignores this option.")
	public boolean client_sodium = true;
	// BLOCK
	public boolean client_block_block_break = true;
	public boolean client_block_ice = true;
	public boolean client_block_mesoglea = true;
	public boolean client_block_sculk_shrieker = true;
	// ENTITY
	public boolean client_entity_allay = true;
	public boolean client_entity_aquatic_movement_fix = true;
	public boolean client_entity_easter_egg = true;
	public boolean client_entity_equipment = true;
	public boolean client_entity_frog = true;
	public boolean client_entity_sunken = true;
	public boolean client_entity_warden = true;
	// ITEM
	public boolean client_item_brush = true;
	public boolean client_item_crossbow = true;
	// PROJECTILE
	public boolean client_projectile_harpoon = true;
	// SNOWLOGGING
	public boolean client_snowlogging = true;
	// WIND
	public boolean client_wind_cloud = true;
	public boolean client_wind_particle = true;

	public static WWMixinsConfig get() {
		return INSTANCE.config();
	}
}
