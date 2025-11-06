package com.example.examplemod.item;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ExampleMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MYSHIT_ITEMS_TAB = CREATIVE_MODE_TABS.register("myshit_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BIBA.get()))
                    .title(Component.translatable("creativetab.examplemod.myshit_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.BIBA.get());
                        output.accept(ModItems.PP.get());

                        output.accept(ModItems.SCHIZO.get());

                        output.accept(ModItems.BIBA_SWORD.get());
                        output.accept(ModItems.BIBA_PICKAXE.get());
                        output.accept(ModItems.BIBA_AXE.get());
                        output.accept(ModItems.BIBA_SHOVEL.get());
                        output.accept(ModItems.BIBA_HOE.get());

                        output.accept(ModItems.PP_TOOL.get());
                    }).build());

    public static final RegistryObject<CreativeModeTab> MYSHIT_BLOCKS_TAB = CREATIVE_MODE_TABS.register("myshit_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.BIBA_BLOCK.get()))
                    .withTabsBefore(MYSHIT_ITEMS_TAB.getId())
                    .title(Component.translatable("creativetab.examplemod.myshit_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.BIBA_BLOCK.get());
                        output.accept(ModBlocks.PP_BLOCK.get());

                        output.accept(ModBlocks.BIBA_ORE.get());
                        output.accept(ModBlocks.PP_ORE.get());

                        output.accept(ModBlocks.CONVERTER.get());
                        output.accept(ModBlocks.BIG_TNT.get());
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);

    }
}
