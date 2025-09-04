package com.oubaid.tools.item;

import com.oubaid.tools.Tools;
import com.oubaid.tools.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup MORE_TOOLS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Tools.MOD_ID, "more_tools"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.SPEAR))
                    .displayName(Text.translatable("itemgroup.tools.more_tools"))
                    .entries((displayContext, entries) -> {

                        entries.add(ModItems.SPEAR);
                        entries.add(ModItems.WIZARD_STONE);
                        //entries.add(ModItems.OUBAID_MUSIC_DISK);
                        entries.add(ModItems.TOTEM_OF_OUBAID);
                        entries.add(ModBlocks.QUALIFILUX);
                        entries.add(ModItems.RAW_QUALIFILUX);

                    }).build());

    public static void registerModItemGroups() {
        Tools.LOGGER.info("registering item groups for"+Tools.MOD_ID);
    }
}
