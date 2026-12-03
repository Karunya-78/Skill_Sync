package com.skillsync.dao;

import com.skillsync.util.DBConnection;

import java.sql.*;

public class ProfileDAO {

    public void viewProfile(int studentId) throws SQLException {

        String studentSql = """
                SELECT name, email
                FROM student
                WHERE student_id = ?
                """;

        String skillsSql = """
                SELECT sk.skill_name
                FROM student_skill ss
                JOIN skill sk
                    ON ss.skill_id = sk.skill_id
                WHERE ss.student_id = ?
                ORDER BY sk.skill_name
                """;

        String projectsSql = """
                SELECT project_name
                FROM project
                WHERE creator_id = ?
                ORDER BY project_name
                """;

        String teamsSql = """
                SELECT p.project_name
                FROM team_member tm
                JOIN project p
                    ON tm.project_id = p.project_id
                WHERE tm.student_id = ?
                ORDER BY p.project_name
                """;

        try (Connection con = DBConnection.getConnection()) {

            // Student information
            try (PreparedStatement ps =
                         con.prepareStatement(studentSql)) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        System.out.println("\n=== My Profile ===");

                        System.out.println(
                                "Name: "
                                + rs.getString("name")
                        );

                        System.out.println(
                                "Email: "
                                + rs.getString("email")
                        );
                    }
                }
            }

            // Skills
            System.out.println("\nSkills:");

            try (PreparedStatement ps =
                         con.prepareStatement(skillsSql)) {

                ps.setInt(1, studentId);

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
                                "No skills added."
                        );
                    }
                }
            }

            // Created projects
            System.out.println("\nProjects Created:");

            try (PreparedStatement ps =
                         con.prepareStatement(projectsSql)) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    while (rs.next()) {

                        found = true;

                        System.out.println(
                                "- "
                                + rs.getString("project_name")
                        );
                    }

                    if (!found) {
                        System.out.println(
                                "No projects created."
                        );
                    }
                }
            }

            // Team memberships
            System.out.println("\nTeam Memberships:");

            try (PreparedStatement ps =
                         con.prepareStatement(teamsSql)) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    while (rs.next()) {

                        found = true;

                        System.out.println(
                                "- "
                                + rs.getString("project_name")
                        );
                    }

                    if (!found) {
                        System.out.println(
                                "No team memberships."
                        );
                    }
                }
            }
        }
    }
}
