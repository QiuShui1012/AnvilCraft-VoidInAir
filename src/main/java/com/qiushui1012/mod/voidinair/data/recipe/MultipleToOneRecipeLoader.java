package com.qiushui1012.mod.voidinair.data.recipe;

import com.qiushui1012.mod.voidinair.init.item.ViaItems;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumRecipeProvider;
import dev.dubhe.anvilcraft.api.recipe.data.NormalDataComponent;
import dev.dubhe.anvilcraft.init.block.ModBlocks;
import dev.dubhe.anvilcraft.init.item.ModComponents;
import dev.dubhe.anvilcraft.init.item.ModItems;
import dev.dubhe.anvilcraft.recipe.multiple.EightToOneSmithingRecipe;
import dev.dubhe.anvilcraft.recipe.multiple.FourToOneSmithingRecipe;

public class MultipleToOneRecipeLoader {
    public static void init(RegistrumRecipeProvider provider) {
        FourToOneSmithingRecipe.builder()
            .material(ModBlocks.TRANSCENDIUM_BLOCK)
            .input(ModItems.ABNORMAL_AMULET)
            .input(ModItems.ANVIL_AMULET)
            .input(ModItems.GEM_AMULET)
            .input(ModItems.NATURE_AMULET)
            .result(ViaItems.ANVILCRAFT_AMULET)
            .save(provider);
        EightToOneSmithingRecipe.builder()
            .material(ModBlocks.TRANSCENDIUM_BLOCK)
            .input(ModItems.COMRADE_AMULET)
            .input(ModItems.FEATHER_AMULET)
            .input(ViaItems.VOID_AMULET)
            .input(ViaItems.BEEHIVE_AMULET)
            .input(ViaItems.GOLD_AMULET)
            .input(ViaItems.DOLPHIN_AMULET)
            .input(ViaItems.PUMPKIN_AMULET)
            .input(ViaItems.ANVILCRAFT_AMULET)
            .resultMerge(
                ViaItems.BLACK_CAT_AMULET,
                NormalDataComponent.of(0, ModComponents.COMRADES),
                NormalDataComponent.of(1, ModComponents.COMRADES),
                NormalDataComponent.of(2, ModComponents.COMRADES),
                NormalDataComponent.of(3, ModComponents.COMRADES),
                NormalDataComponent.of(4, ModComponents.COMRADES),
                NormalDataComponent.of(5, ModComponents.COMRADES),
                NormalDataComponent.of(6, ModComponents.COMRADES),
                NormalDataComponent.of(7, ModComponents.COMRADES)
            )
            .save(provider);
    }
}
