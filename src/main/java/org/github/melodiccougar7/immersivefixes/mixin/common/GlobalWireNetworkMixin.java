package org.github.melodiccougar7.immersivefixes.mixin.common;

import blusunrize.immersiveengineering.api.wires.ConnectionPoint;
import blusunrize.immersiveengineering.api.wires.GlobalWireNetwork;
import blusunrize.immersiveengineering.api.wires.LocalWireNetwork;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.level.ChunkPos;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = GlobalWireNetwork.class, remap = false)
public abstract class GlobalWireNetworkMixin {
    @Shadow @Final private Map<ConnectionPoint, LocalWireNetwork> localNetsByPos;
    @Shadow @Final private Set<LocalWireNetwork> localNetSet;

    @Inject(method = {"getLocalNet(Lblusunrize/immersiveengineering/api/wires/ConnectionPoint;)Lblusunrize/immersiveengineering/api/wires/LocalWireNetwork;", "getNullableLocalNet(Lblusunrize/immersiveengineering/api/wires/ConnectionPoint;)Lblusunrize/immersiveengineering/api/wires/LocalWireNetwork;"}, at = @At(value = "INVOKE", target = "Lblusunrize/immersiveengineering/api/wires/GlobalWireNetwork;processQueuedLoads()V", shift = At.Shift.AFTER), require = 2)
    private void immersiveFixes$forgetStaleMapping(ConnectionPoint pos, CallbackInfoReturnable<LocalWireNetwork> cir) {
        immersiveFixes$forgetIfStale(pos);
    }

    @Inject(method = "getAllConnectorsIn(Lnet/minecraft/world/level/ChunkPos;)Ljava/util/Collection;", at = @At("RETURN"))
    private void immersiveFixes$skipStalePoints(ChunkPos pos, CallbackInfoReturnable<Collection<ConnectionPoint>> cir) {
        cir.getReturnValue().removeIf(this::immersiveFixes$forgetIfStale);
    }

    @Unique private boolean immersiveFixes$forgetIfStale(ConnectionPoint cp) {
        LocalWireNetwork net = localNetsByPos.get(cp);
        if (net == null || net.isValid(cp)) return false;
        localNetsByPos.remove(cp);
        if (net.getConnectionPoints().isEmpty()) localNetSet.remove(net);
        return true;
    }
}
