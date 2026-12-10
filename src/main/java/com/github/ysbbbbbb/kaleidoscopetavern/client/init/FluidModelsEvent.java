package com.github.ysbbbbbb.kaleidoscopetavern.client.init;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;

import static com.github.ysbbbbbb.kaleidoscopetavern.init.ModFluids.*;

@EventBusSubscriber(value = Dist.CLIENT, modid = KaleidoscopeTavern.MOD_ID)
public class FluidModelsEvent {
    @SubscribeEvent
    public static void onRegisterFluidModels(RegisterFluidModelsEvent event) {
        event.register(GRAPE_JUICE_TYPE, getFluidModel(GRAPE_JUICE_ID));
        event.register(ICE_GRAPE_JUICE_TYPE, getFluidModel(ICE_GRAPE_JUICE_ID));
        event.register(GOLD_GRAPE_JUICE_TYPE, getFluidModel(GOLD_GRAPE_JUICE_ID));
        event.register(GREEN_GRAPE_JUICE_TYPE, getFluidModel(GREEN_GRAPE_JUICE_ID));
        event.register(SWEET_BERRIES_JUICE_TYPE, getFluidModel(SWEET_BERRIES_JUICE_ID));
        event.register(GLOW_BERRIES_JUICE_TYPE, getFluidModel(GLOW_BERRIES_JUICE_ID));
    }

    public static FluidModel.Unbaked getFluidModel(Identifier id) {
        var stillTexture = Identifier.fromNamespaceAndPath(id.getNamespace(), "block/%s_still".formatted(id.getPath()));
        var flowingTexture = Identifier.fromNamespaceAndPath(id.getNamespace(), "block/%s_flow".formatted(id.getPath()));

        return new FluidModel.Unbaked(new Material(stillTexture), new Material(flowingTexture), null, null);
    }
}
