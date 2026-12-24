package com.anadooon.aincrad.network;

import com.anadooon.aincrad.AincradMod;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class AincradNetwork {
    private static final String PROTOCOL_VERSION = "1";

    private AincradNetwork() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(AincradMod.MOD_ID).versioned(PROTOCOL_VERSION);

        registrar.playToClient(
                SyncPlayerSaoDataPacket.TYPE,
                SyncPlayerSaoDataPacket.STREAM_CODEC,
                SyncPlayerSaoDataPacket::handleClient
        );
        registrar.playToClient(
                SwitchAlertPacket.TYPE,
                SwitchAlertPacket.STREAM_CODEC,
                SwitchAlertPacket::handleClient
        );
        registrar.playToServer(
                TriggerSwordSkillPacket.TYPE,
                TriggerSwordSkillPacket.STREAM_CODEC,
                TriggerSwordSkillPacket::handleServer
        );
        registrar.playToServer(
                TeleportFloorPacket.TYPE,
                TeleportFloorPacket.STREAM_CODEC,
                TeleportFloorPacket::handleServer
        );
        registrar.playToServer(
                PartyActionPacket.TYPE,
                PartyActionPacket.STREAM_CODEC,
                PartyActionPacket::handleServer
        );
        registrar.playToServer(
                ShopTransactionPacket.TYPE,
                ShopTransactionPacket.STREAM_CODEC,
                ShopTransactionPacket::handleServer
        );
    }
}
