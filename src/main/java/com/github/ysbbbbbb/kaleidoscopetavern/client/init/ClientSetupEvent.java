package com.github.ysbbbbbb.kaleidoscopetavern.client.init;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.block.deco.ChalkboardBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.brew.BarCabinetBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.brew.BarrelBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.brew.PressingTubBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.deco.BarStoolBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.deco.ChalkboardBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.deco.SandwichBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.client.render.block.*;
import com.github.ysbbbbbb.kaleidoscopetavern.client.render.block.state.*;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModBlocks;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(value = Dist.CLIENT, modid = KaleidoscopeTavern.MOD_ID)
public class ClientSetupEvent {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // 其他模组兼容
        // PonderCompat.init();
    }

    @SubscribeEvent
    public static void onEntityRenderers(RegisterEvent event) {
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, reg -> {
            reg.register(ModBlocks.CHALKBOARD_BE.getId(), (BlockEntityRendererProvider<ChalkboardBlockEntity, TextBlockRenderState>) ChalkboardBlockEntityRender::new);
            reg.register(ModBlocks.SANDWICH_BOARD_BE.getId(), (BlockEntityRendererProvider<SandwichBlockEntity, TextBlockRenderState>) SandwichBlockEntityRender::new);
            reg.register(ModBlocks.PRESSING_TUB_BE.getId(), (BlockEntityRendererProvider<PressingTubBlockEntity, PressingTubRenderState>) PressingTubBlockEntityRender::new);
            reg.register(ModBlocks.BARREL_BE.getId(), (BlockEntityRendererProvider<BarrelBlockEntity, BarrelRenderState>) BarrelBlockEntityRender::new);
            reg.register(ModBlocks.BAR_CABINET_BE.getId(), (BlockEntityRendererProvider<BarCabinetBlockEntity, BarCabinetRenderState>) BarCabinetBlockEntityRender::new);
            reg.register(ModBlocks.BAR_STOOL_BE.getId(), (BlockEntityRendererProvider<BarStoolBlockEntity, BarStoolRenderState>) BarStoolBlockEntityRender::new);
        });
    }
}
