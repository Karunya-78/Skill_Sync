package com.skillsync.dao;

import com.skillsync.util.DBConnection;

import java.sql.*;

public class TeamRequestDAO {

    public boolean sendRequest(int projectId, int studentId) throws SQLException {

    String checkSql = """
            SELECT status
            FROM team_request
            WHERE project_id = ?
              AND student_id = ?
            """;

    String insertSql = """
            INSERT INTO team_request(project_id, student_id, status)
            VALUES (?, ?, 'PENDING')
            """;

    try (Connection con = DBConnection.getConnection();
         PreparedStatement checkPs = con.prepareStatement(checkSql)) {

        checkPs.setInt(1, projectId);
        checkPs.setInt(2, studentId);

        try (ResultSet rs = checkPs.executeQuery()) {

            if (rs.next()) {

                String status = rs.getString("status");

                System.out.println(
                        "You have already sent a request for this project."
                );

                System.out.println(
                        "Current status: " + status
                );

                return false;
            }
        }

        try (PreparedStatement insertPs =
                     con.prepareStatement(insertSql)) {

            insertPs.setInt(1, projectId);
            insertPs.setInt(2, studentId);

            return insertPs.executeUpdate() == 1;
        }
    }
}

    public void viewRequests(int creatorId) throws SQLException {

        String sql = """
                SELECT tr.request_id,
                       p.project_name,
                       s.name,
                       s.email,
                       tr.status
                FROM team_request tr
                JOIN project p ON tr.project_id = p.project_id
                JOIN student s ON tr.student_id = s.student_id
                WHERE p.creator_id = ?
                ORDER BY tr.request_id
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, creatorId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    System.out.println(
                            "Request ID: " + rs.getInt("request_id")
                            + " | Project: " + rs.getString("project_name")
                            + " | Student: " + rs.getString("name")
                            + " | Email: " + rs.getString("email")
                            + " | Status: " + rs.getString("status")
                    );
                }
            }
        }
    }

    public void updateRequest(int requestId, String status) throws SQLException {

        String sql = """
                UPDATE team_request
                SET status = ?
                WHERE request_id = ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, requestId);

            ps.executeUpdate();
        }
    }
    public void acceptRequest(int requestId, int creatorId) throws SQLException {

    String findSql = """
            SELECT tr.project_id, tr.student_id
            FROM team_request tr
            JOIN project p ON tr.project_id = p.project_id
            WHERE tr.request_id = ?
              AND p.creator_id = ?
              AND tr.status = 'PENDING'
            """;

    String updateSql = """
            UPDATE team_request
            SET status = 'ACCEPTED'
            WHERE request_id = ?
            """;

    String memberSql = """
            INSERT INTO team_member(project_id, student_id)
            VALUES (?, ?)
            """;

    try (Connection con = DBConnection.getConnection()) {

        con.setAutoCommit(false);

        try (
            PreparedStatement findPs = con.prepareStatement(findSql);
            PreparedStatement updatePs = con.prepareStatement(updateSql);
            PreparedStatement memberPs = con.prepareStatement(memberSql)
        ) {

            findPs.setInt(1, requestId);
            findPs.setInt(2, creatorId);

            ResultSet rs = findPs.executeQuery();

            if (!rs.next()) {
                System.out.println("Invalid request or request is not pending.");
                con.rollback();
                return;
            }

            int projectId = rs.getInt("project_id");
            int studentId = rs.getInt("student_id");

            // Change request status
            updatePs.setInt(1, requestId);
            updatePs.executeUpdate();

            // Add student to team
            memberPs.setInt(1, projectId);
            memberPs.setInt(2, studentId);
            memberPs.executeUpdate();

            con.commit();

            System.out.println("Request accepted!");
            System.out.println("Student added to the team.");

        } catch (SQLException e) {

            con.rollback();
            throw e;
        }
    }
}
public void rejectRequest(int requestId, int creatorId) throws SQLException {

    String sql = """
            UPDATE team_request tr
            JOIN project p ON tr.project_id = p.project_id
            SET tr.status = 'REJECTED'
            WHERE tr.request_id = ?
              AND p.creator_id = ?
              AND tr.status = 'PENDING'
            """;

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, requestId);
        ps.setInt(2, creatorId);

        int rows = ps.executeUpdate();

        if (rows == 1) {
            System.out.println("Request rejected.");
        } else {
            System.out.println("Invalid request or request is not pending.");
        }
    }
}
}
