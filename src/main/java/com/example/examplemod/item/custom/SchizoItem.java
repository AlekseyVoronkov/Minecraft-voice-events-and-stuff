package com.example.examplemod.item.custom;

import com.example.examplemod.block.ModBlocks;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.apache.logging.log4j.core.jmx.Server;

import java.util.Map;

public class SchizoItem extends Item {
    private static final Map<Block, Block> SCHIZO_MAP =
            Map.of(
                    ModBlocks.PP_ORE.get(), ModBlocks.PP_BLOCK.get(),
                    ModBlocks.BIBA_ORE.get(), ModBlocks.BIBA_BLOCK.get(),
                    Blocks.ENCHANTING_TABLE, ModBlocks.CONVERTER.get(),
                    Blocks.DIRT, Blocks.TNT
            );
    public SchizoItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        Level level = pContext.getLevel();
        Block clickedBlock = level.getBlockState(pContext.getClickedPos()).getBlock();

        if(SCHIZO_MAP.containsKey(clickedBlock)) {
            if(!level.isClientSide()) {
                if(clickedBlock == Blocks.DIRT) {
                    PrimedTnt tnt = new PrimedTnt(level,
                            pContext.getClickedPos().getX(),
                            pContext.getClickedPos().getY(),
                            pContext.getClickedPos().getZ(),
                            null);
                    tnt.setFuse(15);
                    level.addFreshEntity(tnt);
                }
                else {
                    level.setBlockAndUpdate(pContext.getClickedPos(), SCHIZO_MAP.get(clickedBlock).defaultBlockState());
                }

                pContext.getItemInHand().hurtAndBreak(1,((ServerLevel) level), ((ServerPlayer) pContext.getPlayer()),
                        item -> pContext.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));

                level.playSound(null, pContext.getClickedPos(), SoundEvents.BAT_DEATH, SoundSource.BLOCKS);
            }
        }

        return InteractionResult.SUCCESS;
    }
}
