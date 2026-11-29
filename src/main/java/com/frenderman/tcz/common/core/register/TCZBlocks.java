package com.frenderman.tcz.common.core.register;

import com.frenderman.tcz.common.block.PillowBlock;
import com.frenderman.tcz.common.block.TableBlock;
import com.frenderman.tcz.common.core.TheComfortZone;
import com.frenderman.tcz.common.item.PillowBlockItem;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class TCZBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(TheComfortZone.MODID);

    public static final List<DeferredBlock<PillowBlock>> PILLOWS = new ArrayList<>();

    public static final DeferredBlock<PillowBlock> BLACK_PILLOW = registerPillow("black_pillow");
    public static final DeferredBlock<PillowBlock> BLUE_PILLOW = registerPillow("blue_pillow");
    public static final DeferredBlock<PillowBlock> BROWN_PILLOW = registerPillow("brown_pillow");
    public static final DeferredBlock<PillowBlock> CYAN_PILLOW = registerPillow("cyan_pillow");
    public static final DeferredBlock<PillowBlock> GRAY_PILLOW = registerPillow("gray_pillow");
    public static final DeferredBlock<PillowBlock> GREEN_PILLOW = registerPillow("green_pillow");
    public static final DeferredBlock<PillowBlock> LIGHT_BLUE_PILLOW = registerPillow("light_blue_pillow");
    public static final DeferredBlock<PillowBlock> LIGHT_GRAY_PILLOW = registerPillow("light_gray_pillow");
    public static final DeferredBlock<PillowBlock> LIME_PILLOW = registerPillow("lime_pillow");
    public static final DeferredBlock<PillowBlock> MAGENTA_PILLOW = registerPillow("magenta_pillow");
    public static final DeferredBlock<PillowBlock> ORANGE_PILLOW = registerPillow("orange_pillow");
    public static final DeferredBlock<PillowBlock> PINK_PILLOW = registerPillow("pink_pillow");
    public static final DeferredBlock<PillowBlock> PURPLE_PILLOW = registerPillow("purple_pillow");
    public static final DeferredBlock<PillowBlock> RED_PILLOW = registerPillow("red_pillow");
    public static final DeferredBlock<PillowBlock> WHITE_PILLOW = registerPillow("white_pillow");
    public static final DeferredBlock<PillowBlock> YELLOW_PILLOW = registerPillow("yellow_pillow");

    public static final DeferredBlock<TableBlock> OAK_TABLE = registerTable("oak_table");

    private static DeferredBlock<PillowBlock> registerPillow(String name) {
        DeferredBlock<PillowBlock> block = BLOCKS.register(name, PillowBlock::new);
        TCZItems.ITEMS.register(name, () -> new PillowBlockItem(block.get(), new Item.Properties()));
        PILLOWS.add(block);
        return block;
    }

    private static DeferredBlock<TableBlock> registerTable(String name) {
        return registerBlock(name, TableBlock::new);
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> blockSupplier) {
        DeferredBlock<T> block = BLOCKS.register(name, blockSupplier);
        TCZItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    public static void onBuildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        ResourceKey<CreativeModeTab> tabKey = event.getTabKey();

        if (tabKey == CreativeModeTabs.COLORED_BLOCKS
                || tabKey == CreativeModeTabs.BUILDING_BLOCKS
                || tabKey == CreativeModeTabs.FUNCTIONAL_BLOCKS
        ) {
            PILLOWS.forEach(event::accept);
        }
        if (tabKey == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(WHITE_PILLOW);
        }
    }
}
