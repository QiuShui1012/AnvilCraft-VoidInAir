package com.qiushui1012.mod.voidinair.data.advancement;

import com.qiushui1012.mod.voidinair.AncVoidInAir;
import com.qiushui1012.mod.voidinair.advancement.criterion.VoidFountainCreateTrigger;
import com.qiushui1012.mod.voidinair.init.block.ViaBlocks;
import com.qiushui1012.mod.voidinair.init.item.ViaItems;
import dev.anvilcraft.lib.v2.registrum.providers.RegistrumAdvancementProvider;
import dev.dubhe.anvilcraft.api.advancement.AdvancementLineHelper;
import dev.dubhe.anvilcraft.constant.SharedTextures;
import net.minecraft.advancements.critereon.ConsumeItemTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;

import java.util.Objects;

public class ViaAdvancementsHandler {
    @SuppressWarnings("unused")
    public static void init(RegistrumAdvancementProvider provider) {
        HolderLookup.Provider registries = Objects.requireNonNull(provider.getProvider());
        HolderGetter<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

        AdvancementLineHelper mainLine = new AdvancementLineHelper(provider, AncVoidInAir.MOD_ID);
        mainLine.next()
            .root(ViaBlocks.BLACK_CAT, SharedTextures.bg("misc", "advancement"))
            .playerFirstDetected("join")
            .save("root");

        AdvancementLineHelper voidLine = mainLine.createBranch();
        voidLine.next()
            .task(ViaItems.TOTEM_OF_VOID, "void_totem")
            .hasItems("has_void_totem", ViaItems.TOTEM_OF_VOID)
            .save("void_totem");
        voidLine.next()
            .task(ViaItems.TOTEM_OF_VOID, "void_totem_consumed")
            .addCriterion("consume_void_totem", ConsumeItemTrigger.TriggerInstance.usedItem(ViaItems.TOTEM_OF_VOID))
            .save("void_totem_consumed");
        voidLine.next()
            .task(ViaItems.VOID_AMULET, "void_amulet")
            .hasItems("has_void_amulet", ViaItems.VOID_AMULET)
            .save("void_amulet");

        AdvancementLineHelper fountainLine = mainLine.createBranch();
        fountainLine.next()
            .task(ViaBlocks.VOID_FOUNTAIN, "void_point")
            .addCriterion("create_void_fountain", VoidFountainCreateTrigger.TriggerInstance.create())
            .save("void_point");
    }
}
