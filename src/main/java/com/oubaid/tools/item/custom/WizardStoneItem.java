package com.oubaid.tools.item.custom;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;

public class WizardStoneItem extends Item {
    public WizardStoneItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {


        World world = target.getWorld();
        if (!world.isClient) {
            BlockPos targetPos = target.getBlockPos();

            summonLight(world, targetPos);
        }

        return super.postHit(stack, target, attacker);
    }

    private void summonLight(World world, BlockPos targetPos) {
        if (world instanceof ServerWorld) {
            LightningEntity lightning = EntityType.LIGHTNING_BOLT.create(world);
            assert lightning != null;
            lightning.refreshPositionAfterTeleport(targetPos.getX(), targetPos.getY(), targetPos.getZ());
            world.spawnEntity(lightning);
        }
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack, context, tooltip, type);

        tooltip.add(Text.translatable("item.tools.wizard_stone.tooltip"));
    }
}
