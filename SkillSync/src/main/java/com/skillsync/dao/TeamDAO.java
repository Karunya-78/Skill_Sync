package com.skillsync.dao;

import com.skillsync.util.DBConnection;

import java.sql.*;

public class TeamDAO {

    public void viewTeam(int projectId) throws SQLException {

    String sql = """
            SELECT s.student_id,
                   s.name,
                   s.email,
                   GROUP_CONCAT(sk.skill_name ORDER BY sk.skill_name SEPARATOR ', ') AS skills
            FROM team_member tm
            JOIN student s
                ON tm.student_id = s.student_id
            LEFT JOIN student_skill ss
                ON s.student_id = ss.student_id
            LEFT JOIN skill sk
                ON ss.skill_id = sk.skill_id
            WHERE tm.project_id = ?
            GROUP BY s.student_id, s.name, s.email
            ORDER BY s.name
            """;

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, projectId);

        try (ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            System.out.println("\n=== Team Members ===");

            while (rs.next()) {

                found = true;

                String skills = rs.getString("skills");

                if (skills == null) {
                    skills = "No skills added";
                }

                System.out.println("\nStudent ID: "
                        + rs.getInt("student_id"));

                System.out.println("Name: "
                        + rs.getString("name"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("Skills: "
                        + skills);

                System.out.println("----------------------------");
            }

            if (!found) {
                System.out.println("No team members yet.");
            }
        }
    }
}
}
