package com.anadooon.aincrad.core.data;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class PartyManager {
    public static final int MAX_PARTY_SIZE = 6;

    private static final Map<UUID, Set<UUID>> PARTIES = new ConcurrentHashMap<>();
    private static final Map<UUID, UUID> PLAYER_TO_LEADER = new ConcurrentHashMap<>();

    private PartyManager() {
    }

    public static Set<UUID> getPartyMembers(UUID playerId) {
        UUID leader = PLAYER_TO_LEADER.get(playerId);
        if (leader == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(PARTIES.getOrDefault(leader, Collections.emptySet()));
    }

    public static Optional<UUID> getLeader(UUID playerId) {
        return Optional.ofNullable(PLAYER_TO_LEADER.get(playerId));
    }

    public static boolean createParty(UUID leaderId) {
        if (PLAYER_TO_LEADER.containsKey(leaderId)) {
            return false;
        }
        Set<UUID> members = ConcurrentHashMap.newKeySet();
        members.add(leaderId);
        PARTIES.put(leaderId, members);
        PLAYER_TO_LEADER.put(leaderId, leaderId);
        return true;
    }

    public static boolean addMember(UUID leaderId, UUID memberId) {
        if (PLAYER_TO_LEADER.containsKey(memberId)) {
            return false;
        }
        Set<UUID> members = PARTIES.get(leaderId);
        if (members == null || members.size() >= MAX_PARTY_SIZE) {
            return false;
        }
        members.add(memberId);
        PLAYER_TO_LEADER.put(memberId, leaderId);
        return true;
    }

    public static void leaveParty(UUID playerId) {
        UUID leader = PLAYER_TO_LEADER.remove(playerId);
        if (leader == null) {
            return;
        }
        Set<UUID> members = PARTIES.get(leader);
        if (members == null) {
            return;
        }
        members.remove(playerId);
        if (members.isEmpty()) {
            PARTIES.remove(leader);
        } else if (leader.equals(playerId)) {
            UUID newLeader = new LinkedHashSet<>(members).iterator().next();
            PARTIES.remove(leader);
            PARTIES.put(newLeader, members);
            for (UUID m : members) {
                PLAYER_TO_LEADER.put(m, newLeader);
            }
        }
    }

    public static boolean areInSameParty(UUID a, UUID b) {
        UUID leaderA = PLAYER_TO_LEADER.get(a);
        return leaderA != null && leaderA.equals(PLAYER_TO_LEADER.get(b));
    }
}
