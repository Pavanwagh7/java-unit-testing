package com.pavan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TeamManager {

    private static final int MAX_TEAM_SIZE = 4;
    private final Map<String, List<String>> teams = new HashMap<>();

    // Practice String assertions (isNotBlank, startsWith, contains) & assertThatThrownBy
    public String registerTeam(String joinCode) {
        if (joinCode == null || joinCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Join code cannot be empty");
        }
        if (teams.containsKey(joinCode)) {
            throw new IllegalStateException("Join code already exists: " + joinCode);
        }
        teams.put(joinCode, new ArrayList<String>());
        return "Team registered with code: " + joinCode;
    }

    // Practice boolean (isTrue) & IllegalStateException / IllegalArgumentException
    public boolean addMember(String joinCode, String studentName) {
        List<String> members = teams.get(joinCode);
        if (members == null) {
            throw new IllegalArgumentException("Invalid join code: " + joinCode);
        }
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }
        if (members.size() >= MAX_TEAM_SIZE) {
            throw new IllegalStateException("Team is full (max 4 members)");
        }
        if (members.contains(studentName)) {
            throw new IllegalArgumentException("Student already in team: " + studentName);
        }
        return members.add(studentName);
    }

    // Practice List assertions (isEmpty, hasSize, contains, containsExactly)
    public List<String> getMembers(String joinCode) {
        List<String> members = teams.get(joinCode);
        if (members == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList<String>(members));
    }

    // Practice Optional assertions (isPresent, isEmpty, contains)
    public Optional<String> getTeamLeader(String joinCode) {
        List<String> members = teams.get(joinCode);
        if (members == null || members.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(members.get(0));
    }

    // Practice Number assertions (isGreaterThan, isCloseTo(..., within(...)))
    public double calculateAverageScore(List<Double> scores) {
        if (scores == null || scores.isEmpty()) {
            throw new IllegalArgumentException("Scores list cannot be empty");
        }
        double sum = 0.0;
        for (Double s : scores) {
            if (s == null || s < 0) {
                throw new IllegalArgumentException("Score must be non-negative");
            }
            sum += s;
        }
        return sum / scores.size();
    }
}