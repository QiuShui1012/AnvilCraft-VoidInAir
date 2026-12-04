package com.qiushui1012.mod.voidinair.init.item;

import com.qiushui1012.mod.voidinair.init.block.ViaBlocks;
import com.qiushui1012.mod.voidinair.util.recipe.BetterShapedRecipeBuilder;
import com.qiushui1012.mod.voidinair.util.recipe.BetterShapelessRecipeBuilder;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import dev.anvilcraft.lib.v2.util.nullness.NonNullConsumer;
import dev.dubhe.anvilcraft.api.amulet.Amulet;
import dev.dubhe.anvilcraft.data.recipe.RegistrumItemRecipeLoader;
import dev.dubhe.anvilcraft.init.block.ModBlocks;
import dev.dubhe.anvilcraft.init.item.ModAmulets;
import dev.dubhe.anvilcraft.init.item.ModComponents;
import dev.dubhe.anvilcraft.init.item.ModItemTags;
import dev.dubhe.anvilcraft.init.item.ModItems;
import dev.dubhe.anvilcraft.recipe.JewelCraftingRecipe;
import dev.dubhe.anvilcraft.util.DataGenUtil;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;

import static com.qiushui1012.mod.voidinair.AncVoidInAir.REGISTRUM;

@SuppressWarnings({"CodeBlock2Expr"})
public class ViaItems {
    public static final ItemEntry<Item> TOTEM_OF_VOID = REGISTRUM
        .item("totem_of_void", Item::new)
        .lang("Totem of Void")
        .properties((properties) -> properties
            .stacksTo(1)
            .rarity(Rarity.UNCOMMON)
        )
        .recipe((ctx, provider) -> {
            BetterShapedRecipeBuilder.shaped(RecipeCategory.MISC, ctx.get())
                .pattern("MMM")
                .pattern("BTB")
                .pattern("MMM")
                .define('T', Items.TOTEM_OF_UNDYING)
                .define('B', ModBlocks.VOID_MATTER_BLOCK)
                .define('M', ModItems.VOID_MATTER)
                .save(provider);
        })
        .tag(ModItemTags.TOTEM)
        .register();

    @SafeVarargs
    private static ItemEntry<Item> createAmuletItem(
        String type,
        ResourceKey<Amulet> amulet,
        int weight,
        NonNullConsumer<JewelCraftingRecipe.Builder> builderConsumer,
        TagKey<Item>... extraTags
    ) {
        return REGISTRUM.item(type + "_amulet", Item::new)
            .properties(properties -> properties.stacksTo(1)
                .component(ModComponents.AMULET, amulet)
                .component(ModComponents.AMULET_WEIGHT, weight))
            .tag(ModItemTags.AMULET)
            .tag(extraTags)
            .recipe(RegistrumItemRecipeLoader.amulet(builderConsumer))
            .register();
    }

    private static ItemEntry<Item> createBigAmuletItem(String type, ResourceKey<Amulet> amulet) {
        return REGISTRUM.item(type + "_amulet", Item::new)
            .properties(properties -> properties.stacksTo(1)
                .component(ModComponents.AMULET, amulet)
                .component(ModComponents.AMULET_WEIGHT, ModAmulets.BIG_AMULET_WEIGHT))
            .tag(ModItemTags.AMULET)
            .register();
    }

    public static final ItemEntry<Item> VOID_AMULET = ViaItems.createAmuletItem(
        "void",
        ViaAmulets.VOID.getKey(),
        ModAmulets.SMALL_AMULET_WEIGHT,
        builder -> builder.requires(ModBlocks.VOID_MATTER_BLOCK, 2)
    );

    public static final ItemEntry<Item> BEEHIVE_AMULET = ViaItems.createAmuletItem(
        "beehive",
        ViaAmulets.BEEHIVE.getKey(),
        ModAmulets.SMALL_AMULET_WEIGHT,
        builder -> builder.requires(Items.HONEYCOMB, 8).requires(Items.HONEY_BLOCK, 2)
    );

    public static final ItemEntry<Item> GOLD_AMULET = ViaItems.createAmuletItem(
        "gold",
        ViaAmulets.GOLD.getKey(),
        ModAmulets.SMALL_AMULET_WEIGHT,
        builder -> builder.requires(Items.GOLD_BLOCK, 2)
    );

    public static final ItemEntry<Item> DOLPHIN_AMULET = ViaItems.createAmuletItem(
        "dolphin",
        ViaAmulets.DOLPHIN.getKey(),
        ModAmulets.SMALL_AMULET_WEIGHT,
        builder -> builder.requires(Items.PRISMARINE_SHARD, 4).requires(Items.PRISMARINE_CRYSTALS, 4)
    );

    public static final ItemEntry<Item> PUMPKIN_AMULET = ViaItems.createAmuletItem(
        "pumpkin",
        ViaAmulets.PUMPKIN.getKey(),
        ModAmulets.SMALL_AMULET_WEIGHT,
        builder -> builder.requires(Items.PUMPKIN_SEEDS, 16).requires(Items.CARVED_PUMPKIN, 4)
    );

    public static final ItemEntry<Item> ANVILCRAFT_AMULET = ViaItems.createBigAmuletItem(
        "anvilcraft",
        ViaAmulets.ANVILCRAFT.getKey()
    );

    public static final ItemEntry<Item> BLACK_CAT_AMULET = ViaItems.createBigAmuletItem(
        "black_cat",
        ViaAmulets.BLACK_CAT.getKey()
    );

    public static final ItemEntry<Item> CRIMSON_BOUND_MATTER = REGISTRUM
        .item("crimson_bound_matter", Item::new)
        .tag(ModItemTags.VOID_RESISTANT)
        .recipe((ctx, provider) -> {
            BetterShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ctx.get(), 9)
                .requires(ViaBlocks.CRIMSON_BOUND_MATTER_BLOCK)
                .save(provider);
        })
        .register();

    public static final ItemEntry<Item> PULP = REGISTRUM
        .item("pulp", Item::new)
        .tag(ViaItemTags.PULP)
        .model(DataGenUtil::noExtraModelOrState)
        .register();

    public static void init() {
    }
}
