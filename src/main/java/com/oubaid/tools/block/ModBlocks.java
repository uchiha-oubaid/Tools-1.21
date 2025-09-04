package com.oubaid.tools.block;

import com.oubaid.tools.Tools;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block QUALIFILUX = registerBlocks("qualifilux",
            new Block(AbstractBlock.Settings.create()
                    .requiresTool()
                    .strength(4f)
                    .sounds(BlockSoundGroup.STONE)));

    private static Block registerBlocks(String name, Block block) {
        registerBlockItems(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(Tools.MOD_ID, name), block);
    }

    private static void registerBlockItems(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(Tools.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        Tools.LOGGER.info("Registering blocks for "+Tools.MOD_ID);
    }
}
