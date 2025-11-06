package com.example.examplemod.datagen;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ExampleMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.BIBA.get());
        basicItem(ModItems.PP.get());
        basicItem(ModItems.SCHIZO.get());

        handheldItem(ModItems.BIBA_SWORD);
        handheldItem(ModItems.BIBA_PICKAXE);
        handheldItem(ModItems.BIBA_AXE);
        handheldItem(ModItems.BIBA_SHOVEL);
        handheldItem(ModItems.BIBA_HOE);

        handheldItem(ModItems.PP_TOOL);
    }

    private ItemModelBuilder handheldItem (RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/handheld")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(ExampleMod.MOD_ID, "item/" + item.getId().getPath()));
    }
}
