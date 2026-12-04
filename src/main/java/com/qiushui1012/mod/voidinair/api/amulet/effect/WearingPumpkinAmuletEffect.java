package com.qiushui1012.mod.voidinair.api.amulet.effect;

import com.qiushui1012.mod.voidinair.init.item.ViaAmuletEffectContextKeys;
import dev.dubhe.anvilcraft.api.amulet.ctx.AmuletEffectContext;
import dev.dubhe.anvilcraft.api.amulet.effect.IAmuletEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public record WearingPumpkinAmuletEffect() implements IAmuletEffect {
    public static final WearingPumpkinAmuletEffect INSTANCE = new WearingPumpkinAmuletEffect();

    @Override
    public void trigger(LivingEntity entity, ItemStack amulet, AmuletEffectContext ctx) {
        ctx.set(ViaAmuletEffectContextKeys.WEARING_PUMPKIN, true);
    }
}
