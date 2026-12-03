package com.skillsync.service;
import java.util.*;
public class MatchingService {
 public static int score(Set<String> student,Set<String> required){
  if(required.isEmpty())return 0; int common=0;
  for(String r:required)for(String s:student)if(r.equalsIgnoreCase(s)){common++;break;}
  return common*100/required.size();
 }
 public static MatchDetails getDetails(
        Set<String> studentSkills,
        Set<String> projectSkills) {

    Set<String> matched =
            new java.util.HashSet<>(studentSkills);

    matched.retainAll(projectSkills);

    Set<String> missing =
            new java.util.HashSet<>(projectSkills);

    missing.removeAll(studentSkills);

    int score = 0;

    if (!projectSkills.isEmpty()) {

        score =
                (matched.size() * 100)
                / projectSkills.size();
    }

    return new MatchDetails(
            matched,
            missing,
            score
    );
}
}
