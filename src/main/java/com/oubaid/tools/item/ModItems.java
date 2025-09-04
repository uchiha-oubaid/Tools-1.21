package com.oubaid.tools.item;

import com.oubaid.tools.Tools;
import com.oubaid.tools.item.custom.ModToolMaterials;
import com.oubaid.tools.item.custom.TotemOfOubaidItem;
import com.oubaid.tools.item.custom.WizardStoneItem;
//import com.oubaid.tools.sound.ModSounds;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModItems {

    public static final Item SPEAR = registerItems("spear",
            new SwordItem(ModToolMaterials.SPEAR_S, new Item.Settings()));
    public static final Item WIZARD_STONE = registerItems("wizard_stone", new WizardStoneItem(new Item.Settings()));

    //public static final Item OUBAID_MUSIC_DISK = registerItems("oubaid_music_disk",
            //new Item(new Item.Settings().jukeboxPlayable(ModSounds.OUBAID_MUSIC_KEY).maxCount(1)));

    public static final Item TOTEM_OF_OUBAID = registerItems("totem_of_oubaid",
            new Item(new Item.Settings().maxCount(1)));

    public static final Item RAW_QUALIFILUX = registerItems("raw_qualifilux",
            new Item(new Item.Settings()) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.tools.raw_qualifilux"));

                    super.appendTooltip(stack, context, tooltip, type);
                }
            });

    // the helper methods
    public static Item registerItems(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Tools.MOD_ID, name), item);
    }

    public static void registerModItems() {
        // this adds the item to the creative tab
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(SPEAR);
            entries.add(WIZARD_STONE);
            //entries.add(OUBAID_MUSIC_DISK);
            entries.add(TOTEM_OF_OUBAID);
            entries.add(RAW_QUALIFILUX);
        });
    }
}