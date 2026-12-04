package com.qiushui1012.mod.voidinair.init.item;

import com.qiushui1012.mod.voidinair.AncVoidInAir;
import dev.dubhe.anvilcraft.api.amulet.ctx.AmuletEffectContextKey;

public class ViaAmuletEffectContextKeys {
    public static final AmuletEffectContextKey<Boolean> WEARING_GOLD = AmuletEffectContextKey.ofBool(AncVoidInAir.of("wearing_gold"));
    public static final AmuletEffectContextKey<Boolean> WEARING_PUMPKIN = AmuletEffectContextKey.ofBool(AncVoidInAir.of("wearing_pumpkin"));
    public static final AmuletEffectContextKey<Double> GUARDIAN_RANGE = AmuletEffectContextKey.ofDouble(AncVoidInAir.of("guardian_range"));
    public static final AmuletEffectContextKey<Boolean> AFFECTING_ELDER = AmuletEffectContextKey.ofBool(AncVoidInAir.of("affecting_elder"));
}
