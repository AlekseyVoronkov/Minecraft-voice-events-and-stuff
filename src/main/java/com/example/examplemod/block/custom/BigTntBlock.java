package com.example.examplemod.block.custom;

import com.example.examplemod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.common.extensions.IForgeBlock;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class BigTntBlock extends Block {

    public BigTntBlock(Properties properties) {
        super(properties);
    }
    private static final ExplosionDamageCalculator USED_PORTAL_DAMAGE_CALCULATOR = new ExplosionDamageCalculator() {
        @Override
        public boolean shouldBlockExplode(Explosion p_345242_, BlockGetter blockGetter, BlockPos blockPos, BlockState blockState, float p_344776_) {
            return blockState.is(Blocks.NETHER_PORTAL) ? false : super.shouldBlockExplode(p_345242_, blockGetter, blockPos, blockState, p_344776_);
        }

        @Override
        public Optional<Float> getBlockExplosionResistance(Explosion pExplosion, BlockGetter blockGetter, BlockPos blockPos, BlockState p_344877_, FluidState fluidState) {
            return p_344877_.is(Blocks.NETHER_PORTAL) ? Optional.empty() : super.getBlockExplosionResistance(pExplosion, blockGetter, blockPos, p_344877_, fluidState);
        }
    };
    private boolean usedPortal;

    private static void spawnCustomParticles(Level level, Explosion explosion, BlockPos tntPos) {
        if (level.isClientSide) {
            int posCounter = 0;

            for (BlockPos pos : explosion.getToBlow()) {
                if(pos.getY() >= tntPos.getY() && pos.getY() <= tntPos.getY() + 20) {
                    posCounter++;

                    if (posCounter % 3 == 0 && pos.getX() % 3 == 0 && pos.getZ() % 3 == 0) {
                        for (int i = 0; i < 5; i++) {
                            double x = pos.getX() + level.random.nextDouble();
                            double y = pos.getY() + level.random.nextDouble();
                            double z = pos.getZ() + level.random.nextDouble();

                            level.addParticle(
                                    ParticleTypes.CHERRY_LEAVES,
                                    x, y, z,
                                    (level.random.nextDouble() - 0.5) * 0.1,
                                    0.1,
                                    (level.random.nextDouble() - 0.5) * 0.1
                            );
                        }
                    }
                }
            }
        }
    }

    private void explode(Level level, BlockPos pPos, @Nullable LivingEntity pEntity) {
        Explosion explosion = level.explode(
                pEntity,
                Explosion.getDefaultDamageSource(level, pEntity),
                this.usedPortal ? USED_PORTAL_DAMAGE_CALCULATOR : null,
                pPos.getX(),
                pPos.getY(),
                pPos.getZ(),
                12.0F,
                true,
                Level.ExplosionInteraction.TNT
        );
        spawnCustomParticles(level, explosion, pPos);
    }
    @Override
    public void onCaughtFire(BlockState state, Level level, BlockPos pos, @Nullable Direction direction, @Nullable LivingEntity igniter) {
        explode(level, pos, igniter);
    }

    @Override
    public void wasExploded(Level pLevel, BlockPos pPos, Explosion pExplosion) {
        explode(pLevel, pPos, pExplosion.getIndirectSourceEntity() );
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack pStack, BlockState pState, Level pLevel,
                                              BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHitResult) {

        if (!pStack.is(ModItems.SCHIZO.get())) {
            return super.useItemOn(pStack, pState, pLevel, pPos, pPlayer, pHand, pHitResult);
        } else {
            onCaughtFire(pState, pLevel, pPos, pHitResult.getDirection(), pPlayer);
            pLevel.setBlock(pPos, Blocks.AIR.defaultBlockState(), 11);
            if (pStack.is(ModItems.SCHIZO.get())) {
                pStack.hurtAndBreak(1, pPlayer, LivingEntity.getSlotForHand(pHand));
            } else {
                pStack.consume(1, pPlayer);
            }

            return ItemInteractionResult.sidedSuccess(pLevel.isClientSide);
        }
    }
}
