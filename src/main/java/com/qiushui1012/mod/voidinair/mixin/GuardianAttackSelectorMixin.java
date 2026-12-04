package com.qiushui1012.mod.voidinair.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.qiushui1012.mod.voidinair.init.item.ViaAmuletEffectContextKeys;
import dev.dubhe.anvilcraft.api.amulet.AmuletManager;
import dev.dubhe.anvilcraft.api.amulet.ctx.AmuletEffectContext;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.ElderGuardian;
import net.minecraft.world.entity.monster.Guardian;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

import javax.annotation.Nullable;

@Mixin(targets = "net.minecraft.world.entity.monster.Guardian$GuardianAttackSelector")
public class GuardianAttackSelectorMixin {
    @Shadow
    @Final
    private Guardian guardian;

    @ModifyConstant(
        method = "test(Lnet/minecraft/world/entity/LivingEntity;)Z",
        constant = @Constant(doubleValue = 9.0F)
    )
    private double decreaseRangeForDolphinAmulet(double constant, @Local(argsOnly = true, ordinal = 0) @Nullable LivingEntity target) {
        if (target == null) return constant;
        AmuletManager manager = AmuletManager.get(target.registryAccess());
        AmuletEffectContext ctx = new AmuletEffectContext();
        ctx.set(ViaAmuletEffectContextKeys.AFFECTING_ELDER, this.guardian instanceof ElderGuardian);
        manager.trigger(target, ctx);
        if (ctx.get(ViaAmuletEffectContextKeys.GUARDIAN_RANGE).isPresent()) {
            return constant / 3.0;
        }
        return constant;
    }
}
