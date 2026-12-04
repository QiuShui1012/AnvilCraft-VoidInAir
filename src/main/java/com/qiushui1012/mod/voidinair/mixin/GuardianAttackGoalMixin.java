package com.qiushui1012.mod.voidinair.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.qiushui1012.mod.voidinair.init.item.ViaAmuletEffectContextKeys;
import dev.dubhe.anvilcraft.api.amulet.AmuletManager;
import dev.dubhe.anvilcraft.api.amulet.ctx.AmuletEffectContext;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Guardian;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(targets = "net.minecraft.world.entity.monster.Guardian$GuardianAttackGoal")
public class GuardianAttackGoalMixin {
    @Shadow
    @Final
    private Guardian guardian;

    @Shadow
    @Final
    private boolean elder;

    @Inject(
        method = "tick",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/monster/Guardian;getNavigation()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;"
        ),
        cancellable = true
    )
    private void checkRangeForDolphinAmulet(CallbackInfo ci, @Local(ordinal = 0) LivingEntity target) {
        AmuletManager manager = AmuletManager.get(target.registryAccess());
        AmuletEffectContext ctx = new AmuletEffectContext();
        ctx.set(ViaAmuletEffectContextKeys.AFFECTING_ELDER, this.elder);
        manager.trigger(target, ctx);
        Optional<Double> range = ctx.get(ViaAmuletEffectContextKeys.GUARDIAN_RANGE);
        if (range.isEmpty()) return;
        if (target.distanceTo(this.guardian) >= range.get()) {
            this.guardian.setTarget(null);
            this.guardian.setActiveAttackTarget(0);
            ci.cancel();
        }
    }
}
