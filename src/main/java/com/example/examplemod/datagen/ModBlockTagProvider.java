package com.example.examplemod.datagen;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.block.ModBlocks;
import com.example.examplemod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ExampleMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.BIBA_BLOCK.get())
                .add(ModBlocks.PP_BLOCK.get())
                .add(ModBlocks.BIBA_ORE.get())
                .add(ModBlocks.PP_ORE.get())
                .add(ModBlocks.CONVERTER.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.BIBA_BLOCK.get())
                .add(ModBlocks.BIBA_ORE.get());

//        tag(BlockTags.NEEDS_DIAMOND_TOOL)
//                .add(ModBlocks.PP_ORE.get())
//                .add(ModBlocks.PP_BLOCK.get());

        tag(ModTags.Blocks.NEEDS_BIBA_TOOL)
                .add(ModBlocks.PP_ORE.get())
                .add(ModBlocks.PP_BLOCK.get())
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_BIBA_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .remove(ModTags.Blocks.NEEDS_BIBA_TOOL);
    }
}
