package com.github.ysbbbbbb.kaleidoscopetavern.client.init;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.client.particle.TapDripParticle;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModParticles;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleResources;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(modid = KaleidoscopeTavern.MOD_ID, value = Dist.CLIENT)
public class ParticleFactoryRegistry {
    @SubscribeEvent
    public static void onRegisterParticleFactory(RegisterEvent event) {
        event.register(ClientRegistries.PARTICLE_PROVIDER, reg -> {
            reg.register(ModParticles.WATER_TAP_DRIP.getId(), ParticleResources.instantiateSpriteParticleRegistration(ModParticles.WATER_TAP_DRIP.get(), TapDripParticle.WaterTapDripParticle::new));
            reg.register(ModParticles.LAVA_TAP_DRIP.getId(), ParticleResources.instantiateSpriteParticleRegistration(ModParticles.LAVA_TAP_DRIP.get(), TapDripParticle.LavaTapDripParticle::new));
        });
    }
}
