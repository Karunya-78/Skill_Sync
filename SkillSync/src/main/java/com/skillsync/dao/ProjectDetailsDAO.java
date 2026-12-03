package com.skillsync.dao;

import com.skillsync.util.DBConnection;

import java.sql.*;

public class ProjectDetailsDAO {

    public void viewDetails(int projectId) throws SQLException {

        String projectSql = """
                SELECT p.project_name,
                       p.description,
                       s.name AS creator_name
                FROM project p
                JOIN student s
                    ON p.creator_id = s.student_id
                WHERE p.project_id = ?
                """;

        String skillsSql = """
                SELECT sk.skill_name
                FROM project_skill ps
                JOIN skill sk
                    ON ps.skill_id = sk.skill_id
                WHERE ps.project_id = ?
                ORDER BY sk.skill_name
                """;

        String membersSql = """
                SELECT s.name
                FROM team_member tm
                JOIN student s
                    ON tm.student_id = s.student_id
                WHERE tm.project_id = ?
                ORDER BY s.name
                """;

        try (Connection con = DBConnection.getConnection()) {

            // Project information
            try (PreparedStatement ps =
                         con.prepareStatement(projectSql)) {

                ps.setInt(1, projectId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        System.out.println("Project not found.");
                        return;
                    }

                    System.out.println("\n=== Project Details ===");

                    System.out.println(
                            "Project: "
                            + rs.getString("project_name")
                    );

                    System.out.println(
                            "Description: "
                            + rs.getString("description")
                    );

                    System.out.println(
                            "Created by: "
                            + rs.getString("creator_name")
                    );
                }
            }

            // Required skills
            System.out.println("\nRequired Skills:");

            try (PreparedStatement ps =
                         con.prepareStatement(skillsSql)) {

                ps.setInt(1, projectId);

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    while (rs.next()) {

                        found = true;

                        System.out.println(
                                "- "
                                + rs.getString("skill_name")
                        );
                    }

                    if (!found) {
                        System.out.println(
                                "No required skills."
                        );
                    }
                }
            }

            // Team members
            System.out.println("\nTeam Members:");

            try (PreparedStatement ps =
                         con.prepareStatement(membersSql)) {

                ps.setInt(1, projectId);

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    while (rs.next()) {

                        found = true;

                        System.out.println(
                                "- "
                                + rs.getString("name")
                        );
                    }

                    if (!found) {
                        System.out.println(
                                "No team members yet."
                        );
                    }
                }
            }
        }
    }
}
