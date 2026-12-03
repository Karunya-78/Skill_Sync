package com.skillsync.service;

import java.util.Set;

public class MatchDetails {

    private Set<String> matchedSkills;
    private Set<String> missingSkills;
    private int score;

    public MatchDetails(
            Set<String> matchedSkills,
            Set<String> missingSkills,
            int score) {

        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
        this.score = score;
    }

    public Set<String> getMatchedSkills() {
        return matchedSkills;
    }

    public Set<String> getMissingSkills() {
        return missingSkills;
    }

    public int getScore() {
        return score;
    }
}
