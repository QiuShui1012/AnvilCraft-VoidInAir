package com.qiushui1012.mod.voidinair.init.item;

import com.google.common.collect.ImmutableList;
import com.qiushui1012.mod.voidinair.AncVoidInAir;
import com.qiushui1012.mod.voidinair.api.amulet.effect.ModifyGuardianRangeAmuletEffect;
import com.qiushui1012.mod.voidinair.api.amulet.effect.SaveEntityFromVoidAmuletEffect;
import com.qiushui1012.mod.voidinair.api.amulet.effect.WearingGoldAmuletEffect;
import com.qiushui1012.mod.voidinair.api.amulet.effect.WearingPumpkinAmuletEffect;
import com.qiushui1012.mod.voidinair.init.entity.ViaDamageTypeTags;
import com.qiushui1012.mod.voidinair.init.entity.ViaEntityTypeTags;
import dev.dubhe.anvilcraft.api.amulet.Amulet;
import dev.dubhe.anvilcraft.api.amulet.effect.GiveMobEffectAmuletEffect;
import dev.dubhe.anvilcraft.api.amulet.effect.IgnoreMobTargetAmuletEffect;
import dev.dubhe.anvilcraft.api.amulet.effect.ImmuneMurdererDamageAmuletEffect;
import dev.dubhe.anvilcraft.api.amulet.effect.ImmuneTypedDamageAmuletEffect;
import dev.dubhe.anvilcraft.api.amulet.effect.WrapOtherAmuletEffect;
import dev.dubhe.anvilcraft.init.item.ModAmulets;
import dev.dubhe.anvilcraft.init.registry.ModRegistryKeys;
import net.minecraft.advancements.critereon.EntityTypePredicate;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.advancements.critereon.TagPredicate;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collections;

public class ViaAmulets {
    private static final DeferredRegister<Amulet> REGISTER = DeferredRegister.create(
        ModRegistryKeys.AMULET,
        AncVoidInAir.MOD_ID
    );

    public static final DeferredHolder<Amulet, Amulet> VOID = REGISTER.register(
        "void",
        () -> Amulet.of(
            SaveEntityFromVoidAmuletEffect.INSTANCE,
            GiveMobEffectAmuletEffect.always(MobEffects.DAMAGE_RESISTANCE, 1),
            ImmuneTypedDamageAmuletEffect.of(ViaDamageTypeTags.VOID_AMULET_VALID)
        )
    );
    public static final DeferredHolder<Amulet, Amulet> BEEHIVE = REGISTER.register(
        "beehive",
        () -> Amulet.of(
            new IgnoreMobTargetAmuletEffect(Collections.singletonList(EntityTypePredicate.of(EntityTypeTags.BEEHIVE_INHABITORS))),
            new ImmuneMurdererDamageAmuletEffect(
                Collections.singletonList(TagPredicate.is(ViaEntityTypeTags.BEEHIVE_AMULET_VALID)),
                Collections.singletonList(TagPredicate.is(ViaEntityTypeTags.BEEHIVE_AMULET_VALID))
            )
        )
    );
    public static final DeferredHolder<Amulet, Amulet> GOLD = REGISTER.register(
        "gold",
        () -> Amulet.of(
            WearingGoldAmuletEffect.INSTANCE,
            new ImmuneMurdererDamageAmuletEffect(
                ImmutableList.of(TagPredicate.is(ViaEntityTypeTags.GOLD_AMULET_VALID)),
                ImmutableList.of(TagPredicate.is(ViaEntityTypeTags.GOLD_AMULET_VALID))
            )
        )
    );
    public static final DeferredHolder<Amulet, Amulet> DOLPHIN = REGISTER.register(
        "dolphin",
        () -> Amulet.of(
            new ModifyGuardianRangeAmuletEffect(3.0, 5.0),
            GiveMobEffectAmuletEffect.notInWater(
                new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 3, 0, false, false),
                MinMaxBounds.Ints.atMost(3600)
            )
        )
    );
    public static final DeferredHolder<Amulet, Amulet> PUMPKIN = REGISTER.register(
        "pumpkin",
        () -> Amulet.of(
            GiveMobEffectAmuletEffect.always(MobEffects.NIGHT_VISION, 3),
            WearingPumpkinAmuletEffect.INSTANCE
        )
    );
    public static final DeferredHolder<Amulet, Amulet> ANVILCRAFT = REGISTER.register(
        "anvilcraft",
        () -> Amulet.of(new WrapOtherAmuletEffect(ImmutableList.of(
            ModAmulets.ABNORMAL.getKey(),
            ModAmulets.ANVIL.getKey(),
            ModAmulets.GEM.getKey(),
            ModAmulets.NATURE.getKey()
        )))
    );
    public static final DeferredHolder<Amulet, Amulet> BLACK_CAT = REGISTER.register(
        "black_cat",
        () -> Amulet.of(new WrapOtherAmuletEffect(ImmutableList.of(
            ModAmulets.COMRADE.getKey(),
            ModAmulets.FEATHER.getKey(),
            ViaAmulets.VOID.getKey(),
            ViaAmulets.BEEHIVE.getKey(),
            ViaAmulets.GOLD.getKey(),
            ViaAmulets.DOLPHIN.getKey(),
            ViaAmulets.PUMPKIN.getKey(),
            ViaAmulets.ANVILCRAFT.getKey()
        )))
    );

    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
}
