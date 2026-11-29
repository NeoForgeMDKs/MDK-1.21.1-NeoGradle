package com.frenderman.tcz.common.item;

import com.frenderman.tcz.common.core.TheComfortZone;
import com.frenderman.tcz.common.core.config.TCZCommonConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.block.Block;

public class PillowBlockItem extends BlockItem {

    public static final ResourceLocation TCZ_KNOCKBACK_ID = TheComfortZone.resourceLoc("pillow_knockback");

    private static ItemAttributeModifiers defaultModifiers = ItemAttributeModifiers.EMPTY;

    public PillowBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    public static void refreshAttributeMod() {
        double knockback = TCZCommonConfig.COMMON.getPillowKnockbackStrength();

        defaultModifiers = ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_KNOCKBACK,
                        new AttributeModifier(TCZ_KNOCKBACK_ID, knockback, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND
                )
                .build();
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
        if (TCZCommonConfig.COMMON.pillowKnockbackEnabled()) {
            return defaultModifiers;
        }
        return super.getDefaultAttributeModifiers(stack);
    }
}
