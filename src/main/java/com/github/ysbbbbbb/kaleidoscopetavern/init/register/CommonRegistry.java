package com.github.ysbbbbbb.kaleidoscopetavern.init.register;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.block.dispenser.BottleBlockDispenseBehavior;
import com.github.ysbbbbbb.kaleidoscopetavern.game.tap.TapBehaviorManager;
import com.github.ysbbbbbb.kaleidoscopetavern.game.tap.impl.*;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(modid = KaleidoscopeTavern.MOD_ID)
public class CommonRegistry {
    @SubscribeEvent
    public static void onSetupEvent(FMLCommonSetupEvent event) {
        event.enqueueWork(CommonRegistry::addTapBehavior);
    }

    @SubscribeEvent
    public static void onRegisterEvent(RegisterEvent event) {
        event.register(Registries.DISPENSE_BEHAVIOR_TYPE, KaleidoscopeTavern.modLoc("place_bottle_block"), () -> BottleBlockDispenseBehavior.MAP_CODEC);
    }

    private static void addTapBehavior() {
        TapBehaviorManager.register(ModBlocks.BARREL.get(), new BarrelTapBehavior());
        TapBehaviorManager.register(Blocks.WATER_CAULDRON, new WaterCauldronTapBehavior());
        TapBehaviorManager.register(Blocks.LAVA_CAULDRON, new LavaCauldronTapBehavior());
        TapBehaviorManager.register(Blocks.BEE_NEST, new BeehiveTapBehavior());
        TapBehaviorManager.register(Blocks.BEEHIVE, new BeehiveTapBehavior());
        TapBehaviorManager.register(Blocks.DRAGON_HEAD, new DragonHeadTapBehavior());
        TapBehaviorManager.register(Blocks.DRAGON_WALL_HEAD, new DragonHeadTapBehavior());
        TapBehaviorManager.register(Blocks.MELON, new WatermelonTapBehavior());
    }
}
