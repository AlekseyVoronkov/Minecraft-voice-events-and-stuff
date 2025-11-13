package com.example.examplemod.item;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.custom.FuellItem;
import com.example.examplemod.item.custom.ModFoodProperties;
import com.example.examplemod.item.custom.PPToolItem;
import com.example.examplemod.item.custom.SchizoItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static net.minecraft.world.item.DiggerItem.createAttributes;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ExampleMod.MOD_ID);

    public static final RegistryObject<Item> BIBA = ITEMS.register("biba",
            () -> new FuellItem(new Item.Properties().food(ModFoodProperties.BIBA), 6666) {
                @Override
                public void appendHoverText(ItemStack pStack, TooltipContext pContext, List<Component> pTooltipComponents, TooltipFlag pTooltipFlag) {
                    pTooltipComponents.add((Component.translatable("tooltip.examplemod.biba")));
                    super.appendHoverText(pStack, pContext, pTooltipComponents, pTooltipFlag);
                }
            });
    public static final RegistryObject<Item> PP = ITEMS.register("pp",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack pStack, TooltipContext pContext, List<Component> pTooltipComponents, TooltipFlag pTooltipFlag) {
                    pTooltipComponents.add((Component.translatable("tooltip.examplemod.pp")));
                    super.appendHoverText(pStack, pContext, pTooltipComponents, pTooltipFlag);
                }
            });

    public static final RegistryObject<Item> SCHIZO = ITEMS.register("schizo",
            () -> new SchizoItem(new Item.Properties().durability(100)) {
                @Override
                public void appendHoverText(ItemStack pStack, TooltipContext pContext, List<Component> pTooltipComponents, TooltipFlag pTooltipFlag) {
                    pTooltipComponents.add((Component.translatable("tooltip.examplemod.schizo")));
                    super.appendHoverText(pStack, pContext, pTooltipComponents, pTooltipFlag);
                }
            });

    public static final RegistryObject<Item> BIBA_SWORD = ITEMS.register("biba_sword",
            () -> new SwordItem(ModToolTiers.BIBA, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.BIBA, 3, -2.4f))));

    public static final RegistryObject<Item> BIBA_PICKAXE = ITEMS.register("biba_pickaxe",
            () -> new PickaxeItem(ModToolTiers.BIBA, new Item.Properties()
                    .attributes(createAttributes(ModToolTiers.BIBA, 1, -2.8f))));

    public static final RegistryObject<Item> BIBA_SHOVEL = ITEMS.register("biba_shovel",
            () -> new ShovelItem(ModToolTiers.BIBA, new Item.Properties()
                    .attributes(createAttributes(ModToolTiers.BIBA, 1.5f, -3.0f))));

    public static final RegistryObject<Item> BIBA_AXE = ITEMS.register("biba_axe",
            () -> new AxeItem(ModToolTiers.BIBA, new Item.Properties()
                    .attributes(createAttributes(ModToolTiers.BIBA, 6, -3.2f))));

    public static final RegistryObject<Item> BIBA_HOE = ITEMS.register("biba_hoe",
            () -> new HoeItem(ModToolTiers.BIBA, new Item.Properties()
                    .attributes(createAttributes(ModToolTiers.BIBA, 0, -3.0f))));

    public static final RegistryObject<Item> PP_TOOL = ITEMS.register("pp_tool",
            () -> new PPToolItem(ModToolTiers.PP, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.PP, 8, -3.0f))));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
