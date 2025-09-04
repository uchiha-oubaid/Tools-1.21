package com.oubaid.tools.datagen;

import com.oubaid.tools.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModRecipeDataGenerator extends FabricRecipeProvider {
    public ModRecipeDataGenerator(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter recipeExporter) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.SPEAR)
                .pattern("  S")
                .pattern(" S ")
                .pattern("T  ")
                .input('S', Items.COBBLESTONE)
                .input('T', Items.STICK)
                .criterion(hasItem(ModItems.SPEAR), conditionsFromItem(ModItems.SPEAR))
                .offerTo(recipeExporter);


    }
}
