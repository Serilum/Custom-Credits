package com.serilum.customcredits.mixin;

import com.serilum.customcredits.util.Util;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientPacketListener.class, priority = 1001)
public class ClientPacketListenerMixin {
	@Inject(method = "setActionBarText(Lnet/minecraft/network/protocol/game/ClientboundSetActionBarTextPacket;)V", at = @At(value = "HEAD"), cancellable = true)
	public void setActionBarText(ClientboundSetActionBarTextPacket packet, CallbackInfo ci) {
		if (Util.showCreditsFromActionBar(packet.getText())) {
			ci.cancel();
		}
	}
}
