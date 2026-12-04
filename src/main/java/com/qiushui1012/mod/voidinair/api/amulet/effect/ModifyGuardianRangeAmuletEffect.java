package com.qiushui1012.mod.voidinair.api.amulet.effect;

import com.qiushui1012.mod.voidinair.init.item.ViaAmuletEffectContextKeys;
import dev.dubhe.anvilcraft.api.amulet.ctx.AmuletEffectContext;
import dev.dubhe.anvilcraft.api.amulet.effect.IAmuletEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public record ModifyGuardianRangeAmuletEffect(double normal, double elder) implements IAmuletEffect {
    public static ModifyGuardianRangeAmuletEffect normal(double normal) {
        return new ModifyGuardianRangeAmuletEffect(normal, -1);
    }

    public static ModifyGuardianRangeAmuletEffect elder(double elder) {
        return new ModifyGuardianRangeAmuletEffect(-1, elder);
    }

    @Override
    public void trigger(LivingEntity entity, ItemStack amulet, AmuletEffectContext ctx) {
        if (ctx.getOrDefault(ViaAmuletEffectContextKeys.AFFECTING_ELDER, false)) {
            if (this.elder < 0) return;
            ctx.set(ViaAmuletEffectContextKeys.GUARDIAN_RANGE, this.elder);
        } else {
            if (this.normal < 0) return;
            ctx.set(ViaAmuletEffectContextKeys.GUARDIAN_RANGE, this.normal);
        }
    }
}
