package com.oubaid.tools;

import com.oubaid.tools.datagen.ModBlockTagDataGenerator;
import com.oubaid.tools.datagen.ModLootTableDataGenerator;
import com.oubaid.tools.datagen.ModModelDataGenerator;
import com.oubaid.tools.datagen.ModRecipeDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class ToolsDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelDataGenerator::new);
        pack.addProvider(ModRecipeDataGenerator::new);
        pack.addProvider(ModLootTableDataGenerator::new);
        pack.addProvider(ModBlockTagDataGenerator::new);
	}
}
