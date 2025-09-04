package com.oubaid.tools;

import com.oubaid.tools.block.ModBlocks;
import com.oubaid.tools.item.ModItemGroups;
import com.oubaid.tools.item.ModItems;
//import com.oubaid.tools.sound.ModSounds;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Tools implements ModInitializer {
	public static final String MOD_ID = "tools";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
        ModItemGroups.registerModItemGroups();
        ModBlocks.registerModBlocks();
        //ModSounds.registerModSounds();
        //ModEntities.registerModEntities();
	}
}