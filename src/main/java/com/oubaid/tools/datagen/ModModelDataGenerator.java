package com.oubaid.tools.datagen;

import com.oubaid.tools.block.ModBlocks;
import com.oubaid.tools.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelDataGenerator extends FabricModelProvider {
    public ModModelDataGenerator(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.QUALIFILUX);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.SPEAR, Models.HANDHELD);
        itemModelGenerator.register(ModItems.WIZARD_STONE, Models.GENERATED);
        //itemModelGenerator.register(ModItems.OUBAID_MUSIC_DISK, Models.GENERATED);
        itemModelGenerator.register(ModItems.TOTEM_OF_OUBAID, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_QUALIFILUX, Models.GENERATED);
    }
}
