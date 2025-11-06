package com.example.examplemod.datagen;

import com.example.examplemod.block.ModBlocks;
import com.example.examplemod.item.ModItems;
import com.example.examplemod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {


    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    @Override
    protected void buildRecipes(RecipeOutput pRecipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.BIBA_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.BIBA.get())
                .unlockedBy(getHasName(ModItems.BIBA.get()), has(ModItems.BIBA.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.PP_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.PP.get())
                .unlockedBy(getHasName(ModItems.PP.get()), has(ModItems.PP.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BIBA_SWORD.get())
                .pattern(" B ")
                .pattern(" B ")
                .pattern(" | ")
                .define('|', Items.STICK)
                .define('B', ModItems.BIBA.get())
                .unlockedBy(getHasName(ModItems.BIBA.get()), has(ModItems.BIBA.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BIBA_PICKAXE.get())
                .pattern("BBB")
                .pattern(" | ")
                .pattern(" | ")
                .define('|', Items.STICK)
                .define('B', ModItems.BIBA.get())
                .unlockedBy(getHasName(ModItems.BIBA.get()), has(ModItems.BIBA.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BIBA_AXE.get())
                .pattern("BB ")
                .pattern("B| ")
                .pattern(" | ")
                .define('|', Items.STICK)
                .define('B', ModItems.BIBA.get())
                .unlockedBy(getHasName(ModItems.BIBA.get()), has(ModItems.BIBA.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BIBA_SHOVEL.get())
                .pattern(" B ")
                .pattern(" | ")
                .pattern(" | ")
                .define('|', Items.STICK)
                .define('B', ModItems.BIBA.get())
                .unlockedBy(getHasName(ModItems.BIBA.get()), has(ModItems.BIBA.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BIBA_HOE.get())
                .pattern("BB ")
                .pattern(" | ")
                .pattern(" | ")
                .define('|', Items.STICK)
                .define('B', ModItems.BIBA.get())
                .unlockedBy(getHasName(ModItems.BIBA.get()), has(ModItems.BIBA.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.SCHIZO.get())
                .pattern("ABA")
                .pattern("ABA")
                .pattern("ABA")
                .define('A', ModItems.BIBA.get())
                .define('B', ModItems.PP.get())
                .unlockedBy(getHasName(ModItems.PP.get()), has(ModItems.PP.get())).save(pRecipeOutput);


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.BIBA.get(), 9)
                .requires(ModBlocks.BIBA_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.BIBA_BLOCK.get()), has(ModBlocks.BIBA_BLOCK.get())).save(pRecipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.PP.get(), 9)
                .requires(ModBlocks.PP_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.PP_BLOCK.get()), has(ModBlocks.PP_BLOCK.get())).save(pRecipeOutput);
    }
}
