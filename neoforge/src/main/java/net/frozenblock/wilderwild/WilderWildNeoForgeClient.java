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

package net.frozenblock.wilderwild;

import com.mojang.blaze3d.vertex.SectionBufferBuilder;
import net.frozenblock.lib.FrozenLibEarlyConstants;
import net.frozenblock.wilderwild.block.snowlogging.SnowloggingUtil;
import net.frozenblock.wilderwild.config.gui.WWMainConfigGui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.AddSectionGeometryEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
@Mod(value = WWPreLoadConstants.MOD_ID, dist = Dist.CLIENT)
public final class WilderWildNeoForgeClient {

	public WilderWildNeoForgeClient(IEventBus modBus) {
		WilderWildClient.init();

		// AFTER register event
		modBus.addListener(FMLClientSetupEvent.class, event -> {
			WilderWildClient.setup();
		});

		if (FrozenLibEarlyConstants.HAS_CLOTH_CONFIG) {
			ModLoadingContext.get().registerExtensionPoint(
				IConfigScreenFactory.class,
				() -> (container, parent) -> WWMainConfigGui.buildScreen(parent)
			);
		}

		// This seems to work only while Sodium's installed, despite being a native NeoForge event.
		// Thanks to this, at least, we can avoid implementing BlockRendererMixin on NeoForge for Sodium.
		NeoForge.EVENT_BUS.addListener(AddSectionGeometryEvent.class, event -> {
			event.addRenderer(context -> {
				final BlockAndTintGetter region = context.getRegion();
				final BlockPos origin = event.getSectionOrigin();
				final BlockPos maxPos = origin.offset(15, 15, 15);

				final BlockQuadOutput quadOutput = (x, y, z, quad, instance) -> {
					final SectionBufferBuilder builder = context.getOrCreateChunkBuffer(quad.materialInfo().layer());
					builder.addQuad(x, y, z, quad, instance);
				};

				for (BlockPos pos : BlockPos.betweenClosed(origin, maxPos)) {
					final BlockState blockState = region.getBlockState(pos);
					if (blockState.isAir()) continue;

					if (!SnowloggingUtil.isSnowlogged(blockState)) continue;

					final BlockState snowEquivalent = SnowloggingUtil.getSnowEquivalent(blockState);
					if (snowEquivalent.getRenderShape() != RenderShape.MODEL) continue;

					context.getBlockRenderer().tesselateBlock(
						quadOutput,
						SectionPos.sectionRelative(pos.getX()),
						SectionPos.sectionRelative(pos.getY()),
						SectionPos.sectionRelative(pos.getZ()),
						region,
						pos,
						snowEquivalent,
						Minecraft.getInstance().getModelManager().getBlockStateModelSet().get(snowEquivalent),
						snowEquivalent.getSeed(pos)
					);
				}
			});
		});
	}
}
