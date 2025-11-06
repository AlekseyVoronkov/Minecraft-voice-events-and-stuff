package com.example.examplemod.block.custom;

import com.example.examplemod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class ConverterBlock extends Block {

    public ConverterBlock(Properties properties) {
        super(properties);
    }

    private static void spawnCustomParticles(Level level, Entity entity) {
        if (level.isClientSide) {
            double x = entity.getX();
            double y = entity.getY() + 0.3;
            double z = entity.getZ();

            for(int i = 0; i < 5; ++i) {

                level.addParticle(
                        ParticleTypes.CHERRY_LEAVES,
                        x, y, z,
                        (level.random.nextDouble() - 0.5) * 0.1,
                        0.5,
                        (level.random.nextDouble() - 0.5) * 0.1
                );
            }
        }
    }

    @Override
    public void stepOn(Level pLevel, BlockPos pPos, BlockState pState, Entity pEntity) {
        if(pEntity instanceof ItemEntity itemEntity) {
            if(itemEntity.getItem().getItem() == Items.TNT) {
                spawnCustomParticles(pLevel, pEntity);
                itemEntity.setItem(new ItemStack(ModBlocks.BIG_TNT.get(), itemEntity.getItem().getCount()));

            }
        }
        super.stepOn(pLevel, pPos, pState, pEntity);
    }
}