package com.frenderman.tcz.common.core;

import com.frenderman.tcz.common.core.config.TCZCommonConfig;
import com.frenderman.tcz.common.core.register.*;
import com.frenderman.tcz.common.event.ConfigEvents;
import com.frenderman.tcz.common.event.EntityEvents;
import com.frenderman.tcz.common.item.PillowBlockItem;
import com.frenderman.tcz.common.tag.TCZBlockTags;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(TheComfortZone.MODID)
public class TheComfortZone {

    public static final String MODID = "thecomfortzone";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public TheComfortZone(IEventBus modEventBus, ModContainer modContainer) {
        // Class loading
        TCZBlockTags.init();

        modEventBus.addListener(TCZBlocks::onBuildCreativeTabs);
        modEventBus.addListener(this::onCommonSetup);
        modEventBus.register(new ConfigEvents());

        NeoForge.EVENT_BUS.register(new EntityEvents());

        TCZBlocks.BLOCKS.register(modEventBus);
        TCZItems.ITEMS.register(modEventBus);
        TCZEntities.ENTITIES.register(modEventBus);
        TCZParticles.PARTICLES.register(modEventBus);
        TCZBlockEntities.BLOCK_ENTITIES.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, TCZCommonConfig.COMMON_SPEC);
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(PillowBlockItem::refreshAttributeMod);
    }

    public static ResourceLocation resourceLoc(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
