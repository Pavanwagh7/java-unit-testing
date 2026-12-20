package com.pavan;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestReporter;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class TeamManagerTest {
	private TeamManager teamManager;
	
	@BeforeEach
	void init (TestInfo testInfo, TestReporter testReporter) {
		teamManager = new TeamManager();
		
		testReporter.publishEntry("Running " + testInfo.getDisplayName() + " " + testInfo.getTags());
	}
	
	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings  = {"   ", "\t", "\n"} )
	void shouldThrowExceptionWhenJoinCodeIsInvalid(String joinCode) {
		assertThatThrownBy(() -> teamManager.registerTeam(joinCode))
        		.isInstanceOf(IllegalArgumentException.class)
        		.hasMessage("Join code cannot be empty");
	}
	
	@Test
	@DisplayName("Should register a valid team and reject duplicate join code")
	void registerTeamTest() {
	    String message = teamManager.registerTeam("TEAM-101");

	    assertThat(message)
	        .isNotBlank()
	        .startsWith("Team registered")
	        .contains("TEAM-101")
	        .isEqualTo("Team registered with code: TEAM-101");

	    assertThatThrownBy(() -> teamManager.registerTeam("TEAM-101"))
	        .isInstanceOf(IllegalStateException.class)
	        .hasMessageContaining("already exists");
	}
	
	@Test
	@DisplayName("Should allow up to 4 members and reject 5th member")
	void addMemberLimitTest() {
	    teamManager.registerTeam("TEAM-101");

	    assertThat(teamManager.addMember("TEAM-101", "Member1")).isTrue();
	    assertThat(teamManager.addMember("TEAM-101", "Member2")).isTrue();
	    assertThat(teamManager.addMember("TEAM-101", "Member3")).isTrue();
	    assertThat(teamManager.addMember("TEAM-101", "Member4")).isTrue();

	    assertThatThrownBy(() -> teamManager.addMember("TEAM-101", "Member5"))
	        .isInstanceOf(IllegalStateException.class)
	        .hasMessageContaining("max 4 members");
	}
	
	@Test
	@DisplayName("Should return team members in insertion order or empty list if missing")
	void getMembersTest() {
	    assertThat(teamManager.getMembers("UNKNOWN")).isNotNull().isEmpty();

	    teamManager.registerTeam("TEAM-101");
	    teamManager.addMember("TEAM-101", "Member1");
	    teamManager.addMember("TEAM-101", "Member2");

	    assertThat(teamManager.getMembers("TEAM-101"))
	        .hasSize(2)
	        .contains("Member1")
	        .containsExactly("Member1", "Member2")
	        .doesNotContain("Member3");
	}
	
	@Test
	@DisplayName("Should return first member as leader when team is non-empty")
	void getTeamLeaderTest() {
	    teamManager.registerTeam("TEAM-101");
	    assertThat(teamManager.getTeamLeader("TEAM-101")).isEmpty();

	    teamManager.addMember("TEAM-101", "Leader1");
	    teamManager.addMember("TEAM-101", "Member2");

	    assertThat(teamManager.getTeamLeader("TEAM-101"))
	        .isPresent()
	        .contains("Leader1");
	}
	
	@Test
	@DisplayName("Should calculate average score within tolerance and reject negative scores")
	void calculateAverageScoreTest() {
	    double avg = teamManager.calculateAverageScore(Arrays.asList(85.0, 90.0, 92.0));

	    assertThat(avg)
	        .isGreaterThan(80.0)
	        .isBetween(85.0, 95.0)
	        .isCloseTo(89.0, within(0.01));

	    assertThatThrownBy(() -> teamManager.calculateAverageScore(Arrays.asList(80.0, -5.0)))
	        .isInstanceOf(IllegalArgumentException.class)
	        .hasMessage("Score must be non-negative");
	}
}