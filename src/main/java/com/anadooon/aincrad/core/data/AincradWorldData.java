package com.anadooon.aincrad.core.data;

import com.anadooon.aincrad.AincradMod;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.HashSet;
import java.util.Set;

public class AincradWorldData extends SavedData {
    private static final String DATA_NAME = "aincrad_world_data";

    public static final Codec<AincradWorldData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("highestUnlockedFloor").forGetter(AincradWorldData::getHighestUnlockedFloor),
            Codec.STRING.listOf().fieldOf("defeatedBosses").forGetter(d -> d.defeatedBosses.stream().toList()),
            Codec.LONG.fieldOf("structureSeed").forGetter(AincradWorldData::getStructureSeed)
    ).apply(instance, (highestFloor, bosses, seed) -> new AincradWorldData(highestFloor, new HashSet<>(bosses), seed)));

    public static final SavedDataType<AincradWorldData> TYPE = new SavedDataType<>(
            Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, DATA_NAME),
            AincradWorldData::new,
            CODEC,
            null
    );

    private int highestUnlockedFloor;
    private final Set<String> defeatedBosses;
    private long structureSeed;

    public AincradWorldData() {
        this(1, new HashSet<>(), 0L);
    }

    public AincradWorldData(int highestUnlockedFloor, Set<String> defeatedBosses, long structureSeed) {
        this.highestUnlockedFloor = Math.max(1, Math.min(10, highestUnlockedFloor));
        this.defeatedBosses = new HashSet<>(defeatedBosses);
        this.structureSeed = structureSeed;
    }

    public static AincradWorldData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(TYPE);
    }

    public int getHighestUnlockedFloor() {
        return highestUnlockedFloor;
    }

    public boolean isFloorUnlocked(int floor) {
        return floor >= 1 && floor <= highestUnlockedFloor;
    }

    public void unlockFloor(int floor) {
        if (floor > this.highestUnlockedFloor && floor <= 10) {
            this.highestUnlockedFloor = floor;
            setDirty();
        }
    }

    public boolean isBossDefeated(String bossId) {
        return defeatedBosses.contains(bossId);
    }

    public void markBossDefeated(String bossId, int unlockedFloor) {
        boolean changed = defeatedBosses.add(bossId);
        if (unlockedFloor > this.highestUnlockedFloor && unlockedFloor <= 10) {
            this.highestUnlockedFloor = unlockedFloor;
            changed = true;
        }
        if (changed) {
            setDirty();
        }
    }

    public long getStructureSeed() {
        return structureSeed;
    }

    public void setStructureSeed(long structureSeed) {
        this.structureSeed = structureSeed;
        setDirty();
    }
}
