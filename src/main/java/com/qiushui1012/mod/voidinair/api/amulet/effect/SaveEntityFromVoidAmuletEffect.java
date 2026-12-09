package com.qiushui1012.mod.voidinair.api.amulet.effect;

import com.qiushui1012.mod.voidinair.item.totem.TotemOfVoidHandler;
import dev.dubhe.anvilcraft.api.amulet.ctx.AmuletEffectContext;
import dev.dubhe.anvilcraft.api.amulet.effect.IAmuletEffect;
import dev.dubhe.anvilcraft.init.item.ModAmuletEffectContextKeys;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public record SaveEntityFromVoidAmuletEffect() implements IAmuletEffect {
    public static final SaveEntityFromVoidAmuletEffect INSTANCE = new SaveEntityFromVoidAmuletEffect();

    @Override
    public void trigger(LivingEntity entity, ItemStack amulet, AmuletEffectContext ctx) {
        if (!ctx.getOrDefault(ModAmuletEffectContextKeys.ENABLED, false)) return;
        if (entity.getY() > entity.level().getMinBuildHeight()) return;
        TotemOfVoidHandler.saveEntityFromVoid(entity, null);
    }
}
