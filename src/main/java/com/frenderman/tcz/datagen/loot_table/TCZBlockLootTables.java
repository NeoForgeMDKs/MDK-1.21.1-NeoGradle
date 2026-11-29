package com.frenderman.tcz.datagen.loot_table;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.HashSet;
import java.util.Set;

import static com.frenderman.tcz.common.core.register.TCZBlocks.*;

public class TCZBlockLootTables extends BlockLootSubProvider {

    private final Set<Block> knownBlocks = new HashSet<>();

    public TCZBlockLootTables(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void add(Block block, LootTable.Builder table) {
        super.add(block, table);
        this.knownBlocks.add(block);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return this.knownBlocks;
    }

    @Override
    protected void generate() {
        this.dropSelf(BLACK_PILLOW.get());
        this.dropSelf(BLUE_PILLOW.get());
        this.dropSelf(BROWN_PILLOW.get());
        this.dropSelf(CYAN_PILLOW.get());
        this.dropSelf(GRAY_PILLOW.get());
        this.dropSelf(GREEN_PILLOW.get());
        this.dropSelf(LIGHT_BLUE_PILLOW.get());
        this.dropSelf(LIGHT_GRAY_PILLOW.get());
        this.dropSelf(LIME_PILLOW.get());
        this.dropSelf(MAGENTA_PILLOW.get());
        this.dropSelf(ORANGE_PILLOW.get());
        this.dropSelf(PINK_PILLOW.get());
        this.dropSelf(PURPLE_PILLOW.get());
        this.dropSelf(RED_PILLOW.get());
        this.dropSelf(WHITE_PILLOW.get());
        this.dropSelf(YELLOW_PILLOW.get());
    }
}
