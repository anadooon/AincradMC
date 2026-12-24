package com.anadooon.aincrad.core.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlayerSaoData {
    public enum CursorColor {
        GREEN,
        ORANGE,
        RED
    }

    public static final Codec<CursorColor> CURSOR_CODEC = Codec.STRING.xmap(
            s -> {
                try {
                    return CursorColor.valueOf(s);
                } catch (IllegalArgumentException e) {
                    return CursorColor.GREEN;
                }
            },
            CursorColor::name
    );

    public static final MapCodec<PlayerSaoData> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.INT.fieldOf("level").forGetter(PlayerSaoData::getLevel),
            Codec.LONG.fieldOf("xp").forGetter(PlayerSaoData::getXp),
            Codec.DOUBLE.fieldOf("baseAtk").forGetter(PlayerSaoData::getBaseAtk),
            Codec.DOUBLE.fieldOf("baseDef").forGetter(PlayerSaoData::getBaseDef),
            Codec.LONG.fieldOf("col").forGetter(PlayerSaoData::getCol),
            CURSOR_CODEC.fieldOf("cursor").forGetter(PlayerSaoData::getCursor),
            Codec.INT.fieldOf("currentFloor").forGetter(PlayerSaoData::getCurrentFloor),
            Codec.BOOL.fieldOf("dualWieldUnlocked").forGetter(PlayerSaoData::isDualWieldUnlocked),
            Codec.STRING.listOf().fieldOf("unlockedSkills").forGetter(PlayerSaoData::getUnlockedSkills),
            Codec.unboundedMap(Codec.STRING, Codec.INT).fieldOf("skillCooldowns").forGetter(PlayerSaoData::getSkillCooldowns)
    ).apply(instance, PlayerSaoData::new));

    private int level;
    private long xp;
    private double baseAtk;
    private double baseDef;
    private long col;
    private CursorColor cursor;
    private int currentFloor;
    private boolean dualWieldUnlocked;
    private final List<String> unlockedSkills;
    private final Map<String, Integer> skillCooldowns;

    public PlayerSaoData() {
        this(1, 0L, 5.0, 2.0, 100L, CursorColor.GREEN, 1, false,
                new ArrayList<>(List.of("slant", "vertical", "horizontal")),
                new HashMap<>());
    }

    public PlayerSaoData(int level, long xp, double baseAtk, double baseDef, long col,
                         CursorColor cursor, int currentFloor, boolean dualWieldUnlocked,
                         List<String> unlockedSkills, Map<String, Integer> skillCooldowns) {
        this.level = Math.max(1, level);
        this.xp = Math.max(0L, xp);
        this.baseAtk = baseAtk;
        this.baseDef = baseDef;
        this.col = Math.max(0L, col);
        this.cursor = cursor != null ? cursor : CursorColor.GREEN;
        this.currentFloor = Math.max(1, Math.min(10, currentFloor));
        this.dualWieldUnlocked = dualWieldUnlocked;
        this.unlockedSkills = new ArrayList<>(unlockedSkills);
        this.skillCooldowns = new HashMap<>(skillCooldowns);
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = Math.max(1, Math.min(100, level));
    }

    public long getXp() {
        return xp;
    }

    public void setXp(long xp) {
        this.xp = Math.max(0L, xp);
    }

    public void addXp(long amount) {
        if (amount <= 0) {
            return;
        }
        this.xp += amount;
        long needed = xpForNextLevel();
        while (this.xp >= needed && this.level < 100) {
            this.xp -= needed;
            this.level++;
            this.baseAtk += 1.5;
            this.baseDef += 1.0;
            needed = xpForNextLevel();
        }
    }

    public long xpForNextLevel() {
        return 100L * level * level;
    }

    public double getBaseAtk() {
        return baseAtk;
    }

    public void setBaseAtk(double baseAtk) {
        this.baseAtk = Math.max(1.0, baseAtk);
    }

    public double getBaseDef() {
        return baseDef;
    }

    public void setBaseDef(double baseDef) {
        this.baseDef = Math.max(0.0, baseDef);
    }

    public long getCol() {
        return col;
    }

    public void setCol(long col) {
        this.col = Math.max(0L, col);
    }

    public void addCol(long amount) {
        this.col = Math.max(0L, this.col + amount);
    }

    public boolean spendCol(long amount) {
        if (amount < 0 || this.col < amount) {
            return false;
        }
        this.col -= amount;
        return true;
    }

    public CursorColor getCursor() {
        return cursor;
    }

    public void setCursor(CursorColor cursor) {
        this.cursor = cursor != null ? cursor : CursorColor.GREEN;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = Math.max(1, Math.min(10, currentFloor));
    }

    public boolean isDualWieldUnlocked() {
        return dualWieldUnlocked;
    }

    public void setDualWieldUnlocked(boolean dualWieldUnlocked) {
        this.dualWieldUnlocked = dualWieldUnlocked;
    }

    public List<String> getUnlockedSkills() {
        return unlockedSkills;
    }

    public boolean hasSkill(String skillId) {
        return unlockedSkills.contains(skillId);
    }

    public void unlockSkill(String skillId) {
        if (!unlockedSkills.contains(skillId)) {
            unlockedSkills.add(skillId);
        }
    }

    public Map<String, Integer> getSkillCooldowns() {
        return skillCooldowns;
    }

    public int getCooldown(String skillId) {
        return skillCooldowns.getOrDefault(skillId, 0);
    }

    public void setCooldown(String skillId, int ticks) {
        if (ticks <= 0) {
            skillCooldowns.remove(skillId);
        } else {
            skillCooldowns.put(skillId, ticks);
        }
    }

    public void tickCooldowns() {
        skillCooldowns.entrySet().removeIf(entry -> {
            int next = entry.getValue() - 1;
            if (next <= 0) {
                return true;
            }
            entry.setValue(next);
            return false;
        });
    }
}
