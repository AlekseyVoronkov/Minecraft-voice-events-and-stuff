package com.example.examplemod.item.custom;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {
    public static final FoodProperties BIBA = new FoodProperties.Builder().nutrition(6)
            .saturationModifier(4)
            .effect(new MobEffectInstance(MobEffects.BLINDNESS, 50), 0.50f).build();
}
