package com.oubaid.tools.datagen;

import com.oubaid.tools.block.ModBlocks;
import com.oubaid.tools.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLootTableDataGenerator extends FabricBlockLootTableProvider {
    public ModLootTableDataGenerator(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.QUALIFILUX, oreDrops(ModBlocks.QUALIFILUX, ModItems.RAW_QUALIFILUX));
    }
}
