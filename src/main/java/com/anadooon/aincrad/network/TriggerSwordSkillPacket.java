package com.anadooon.aincrad.network;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.registry.ModDataAttachments;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record TriggerSwordSkillPacket(String skillId) implements CustomPacketPayload {
    public static final Type<TriggerSwordSkillPacket> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "trigger_sword_skill"));

    public static final StreamCodec<RegistryFriendlyByteBuf, TriggerSwordSkillPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.STRING_UTF8, TriggerSwordSkillPacket::skillId,
                    TriggerSwordSkillPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(TriggerSwordSkillPacket pkt, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player) || !player.isAlive()) {
                return;
            }
            PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
            if (!data.hasSkill(pkt.skillId()) || data.getCooldown(pkt.skillId()) > 0) {
                return;
            }
            AincradMod.LOGGER.debug("Player {} triggered Sword Skill {}", player.getName().getString(), pkt.skillId());
        });
    }
}
