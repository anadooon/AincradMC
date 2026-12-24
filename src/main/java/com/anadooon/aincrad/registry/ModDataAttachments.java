package com.anadooon.aincrad.registry;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.core.data.PlayerSaoData;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class ModDataAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, AincradMod.MOD_ID);

    public static final Supplier<AttachmentType<PlayerSaoData>> PLAYER_SAO_DATA =
            ATTACHMENT_TYPES.register("player_sao_data", () ->
                    AttachmentType.builder(PlayerSaoData::new)
                            .serialize(PlayerSaoData.MAP_CODEC)
                            .copyOnDeath()
                            .build()
            );

    private ModDataAttachments() {
    }
}
