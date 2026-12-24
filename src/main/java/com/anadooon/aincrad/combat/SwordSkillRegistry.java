package com.anadooon.aincrad.combat;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class SwordSkillRegistry {
    private static final Map<String, SwordSkill> SKILLS = new LinkedHashMap<>();

    static {
        register(new SwordSkill("slant", 1.35, 3.5, 90.0, 0.25, 40, 8, false, 0x38BDF8));
        register(new SwordSkill("vertical", 1.45, 3.5, 45.0, 0.20, 45, 10, false, 0x60A5FA));
        register(new SwordSkill("horizontal", 1.40, 3.8, 140.0, 0.15, 50, 10, false, 0x22D3EE));
        register(new SwordSkill("sonic_leap", 1.65, 4.5, 60.0, 1.15, 80, 14, false, 0xA855F7));
        register(new SwordSkill("rage_spike", 1.55, 4.2, 50.0, 0.90, 70, 12, false, 0xEF4444));
        register(new SwordSkill("linear", 1.50, 4.8, 35.0, 0.65, 60, 10, false, 0xF59E0B));
        register(new SwordSkill("starburst_stream", 2.80, 4.5, 120.0, 0.55, 160, 24, true, 0x38BDF8));
    }

    private SwordSkillRegistry() {
    }

    private static void register(SwordSkill skill) {
        SKILLS.put(skill.id(), skill);
    }

    public static Optional<SwordSkill> get(String id) {
        return Optional.ofNullable(SKILLS.get(id));
    }

    public static Map<String, SwordSkill> all() {
        return Collections.unmodifiableMap(SKILLS);
    }
}
