package com.frenderman.tcz.datagen;

import com.frenderman.tcz.common.core.TheComfortZone;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.ModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import static com.frenderman.tcz.common.core.register.TCZBlocks.*;

public class TCZBlockStateProvider extends BlockStateProvider {

    public TCZBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, TheComfortZone.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        this.pillowBlock(BLACK_PILLOW.get());
        this.pillowBlock(BLUE_PILLOW.get());
        this.pillowBlock(BROWN_PILLOW.get());
        this.pillowBlock(CYAN_PILLOW.get());
        this.pillowBlock(GRAY_PILLOW.get());
        this.pillowBlock(GREEN_PILLOW.get());
        this.pillowBlock(LIGHT_BLUE_PILLOW.get());
        this.pillowBlock(LIGHT_GRAY_PILLOW.get());
        this.pillowBlock(LIME_PILLOW.get());
        this.pillowBlock(MAGENTA_PILLOW.get());
        this.pillowBlock(ORANGE_PILLOW.get());
        this.pillowBlock(PINK_PILLOW.get());
        this.pillowBlock(PURPLE_PILLOW.get());
        this.pillowBlock(RED_PILLOW.get());
        this.pillowBlock(WHITE_PILLOW.get());
        this.pillowBlock(YELLOW_PILLOW.get());
    }

    private String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    private ResourceLocation texture(String path) {
        return ResourceLocation.fromNamespaceAndPath(TheComfortZone.MODID, ModelProvider.BLOCK_FOLDER + "/" + path);
    }

    private void pillowBlock(Block pillowBlock) {
        String name = name(pillowBlock);

        ModelFile model = models().withExistingParent(name, TheComfortZone.MODID + ":block/pillow")
                .texture("side", texture(name))
                .texture("bottom", texture(name + "_bottom"))
                .texture("top", texture(name + "_top"));

        getVariantBuilder(pillowBlock)
                .forAllStates(state -> ConfiguredModel.builder()
                        .modelFile(model)
                        .build());
        simpleBlockItem(pillowBlock, model);
    }
}
