package com.qiushui1012.mod.voidinair.data.recipe;

import com.qiushui1012.mod.voidinair.init.block.ViaBlocks;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumRecipeProvider;
import dev.dubhe.anvilcraft.init.item.ModItems;
import dev.dubhe.anvilcraft.recipe.anvil.wrap.MeshRecipe;
import net.minecraft.world.item.Items;

public class MeshRecipeLoader {
    public static void init(RegistrumRecipeProvider provider) {
        MeshRecipe.builder()
            .requires(ViaBlocks.DEEPSLATE_CHIPS, 1)
            .result(ViaBlocks.DEEPSLATE_CHIPS, 0.5F)
            .result(Items.REDSTONE, 0.015F)
            .result(Items.LAPIS_LAZULI, 0.015F)
            .result(Items.GOLD_NUGGET, 0.01F)
            .result(Items.IRON_INGOT, 0.005F)
            .result(Items.COAL, 0.0025F)
            .result(Items.DIAMOND, 0.001F)
            .result(Items.EMERALD, 0.001F)
            .result(ModItems.EARTH_CORE_SHARD, 0.0002F)
            .result(ModItems.VOID_MATTER, 0.0002F)
            .save(provider);

        MeshRecipe.builder()
            .requires(ViaBlocks.BLACK_SAND)
            .result(ViaBlocks.BLACK_SAND, 0.5F)
            .result(Items.COAL, 0.1F)
            .result(ModItems.TUNGSTEN_NUGGET, 0.05F)
            .save(provider);
    }
}
