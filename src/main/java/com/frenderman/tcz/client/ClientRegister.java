package com.frenderman.tcz.client;

import com.frenderman.tcz.client.particle.PillowFeatherExplosionParticle;
import com.frenderman.tcz.client.particle.PillowFeatherImpactParticle;
import com.frenderman.tcz.client.particle.PillowFeatherParticle;
import com.frenderman.tcz.client.renderer.misc.NoRenderer;
import com.frenderman.tcz.common.core.TheComfortZone;
import com.frenderman.tcz.common.core.register.TCZEntities;
import com.frenderman.tcz.common.core.register.TCZParticles;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(value = Dist.CLIENT, modid = TheComfortZone.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ClientRegister {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {

    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(TCZEntities.RIDEABLE_DUMMY_ENTITY.get(), NoRenderer::new);
    }

    @SubscribeEvent
    public static void registerParticleFactories(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(TCZParticles.PILLOW_FEATHER.get(), PillowFeatherParticle.Provider::new);
        event.registerSpecial(TCZParticles.PILLOW_FEATHER_POOF.get(), new PillowFeatherExplosionParticle.Provider());
        event.registerSpecial(TCZParticles.PILLOW_FEATHER_IMPACT.get(), new PillowFeatherImpactParticle.Provider());
    }
}
