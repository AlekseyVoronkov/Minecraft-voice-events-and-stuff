package com.example.examplemod.item;

import com.example.examplemod.util.ModTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class ModToolTiers {
    public static final Tier BIBA = new ForgeTier(3000, 10, 6f, 40,
            ModTags.Blocks.NEEDS_BIBA_TOOL, () -> Ingredient.of(ModItems.BIBA.get()),
            ModTags.Blocks.INCORRECT_FOR_BIBA_TOOL);

    public static final Tier PP = new ForgeTier(10000, 15, 9f, 80,
            ModTags.Blocks.NEEDS_BIBA_TOOL, () -> Ingredient.of(ModItems.BIBA.get()),
            ModTags.Blocks.INCORRECT_FOR_BIBA_TOOL);
}
