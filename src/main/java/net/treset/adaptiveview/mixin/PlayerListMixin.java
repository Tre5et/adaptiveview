package net.treset.adaptiveview.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.players.PlayerList;
import net.treset.adaptiveview.AdaptiveViewMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    // we just prevent the ClientboundSetChunkCacheRadiusPacket from being sent to the players
    @WrapWithCondition(method = "setViewDistance",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/players/PlayerList;broadcastAll(Lnet/minecraft/network/protocol/Packet;)V"
            ))
    public boolean redirectBroadcastAll(PlayerList instance, Packet<?> packet) {
        return !AdaptiveViewMod.getConfig().enabledPreventClientChunkReloading();
    }
}
