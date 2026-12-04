package com.qiushui1012.mod.voidinair.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.qiushui1012.mod.voidinair.init.item.ViaAmuletEffectContextKeys;
import dev.dubhe.anvilcraft.api.amulet.AmuletManager;
import dev.dubhe.anvilcraft.api.amulet.ctx.AmuletEffectContext;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.ElderGuardian;
import net.minecraft.world.entity.monster.Guardian;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TargetingConditions.class)
public class TargetingConditionsMixin {
    @Definition(id = "d1", local = @Local(type = double.class, ordinal = 1))
    @Expression("d1 * d1")
    @ModifyExpressionValue(method = "test", at = @At("MIXINEXTRAS:EXPRESSION"))
    private double decreaseRangeForDolphinAmulet(
        double original,
        @Local(argsOnly = true, ordinal = 0) LivingEntity targeter,
        @Local(argsOnly = true, ordinal = 1) LivingEntity target
    ) {
        if (!(targeter instanceof Guardian guardian)) return original;
        AmuletManager manager = AmuletManager.get(target.registryAccess());
        AmuletEffectContext ctx = new AmuletEffectContext();
        ctx.set(ViaAmuletEffectContextKeys.AFFECTING_ELDER, guardian instanceof ElderGuardian);
        manager.trigger(target, ctx);
        if (ctx.get(ViaAmuletEffectContextKeys.GUARDIAN_RANGE).isPresent()) {
            return original / 5.0;
        }
        return original;
    }
}
