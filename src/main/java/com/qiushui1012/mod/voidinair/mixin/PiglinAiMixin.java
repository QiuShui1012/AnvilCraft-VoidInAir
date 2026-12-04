package com.qiushui1012.mod.voidinair.mixin;

import com.qiushui1012.mod.voidinair.init.item.ViaAmuletEffectContextKeys;
import dev.dubhe.anvilcraft.api.amulet.AmuletManager;
import dev.dubhe.anvilcraft.api.amulet.ctx.AmuletEffectContext;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PiglinAi.class)
public class PiglinAiMixin {
    @Inject(method = "isWearingGold", at = @At("HEAD"), cancellable = true)
    private static void checkForGoldAmulet(LivingEntity livingEntity, CallbackInfoReturnable<Boolean> cir) {
        AmuletManager manager = AmuletManager.get(livingEntity.registryAccess());
        AmuletEffectContext ctx = new AmuletEffectContext();
        manager.trigger(livingEntity, ctx);
        if (ctx.getOrDefault(ViaAmuletEffectContextKeys.WEARING_GOLD, false)) {
            cir.setReturnValue(true);
        }
    }
}
