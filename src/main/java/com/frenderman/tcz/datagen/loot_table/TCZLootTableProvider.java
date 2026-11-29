package com.frenderman.tcz.datagen.loot_table;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.WritableRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.ValidationContext;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class TCZLootTableProvider extends LootTableProvider {

    public TCZLootTableProvider(PackOutput packOutput, List<SubProviderEntry> providers, CompletableFuture<HolderLookup.Provider> registries) {
        super(packOutput, Set.of(), providers, registries);
    }

    @Override
    protected void validate(WritableRegistry<LootTable> writableregistry, ValidationContext validationcontext, ProblemReporter.Collector problemreporter$collector) {
        // No validation
    }
}
