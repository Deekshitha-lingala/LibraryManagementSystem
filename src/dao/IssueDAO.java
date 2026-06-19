package dao;

import util.DBConnection;
import model.Issue;

import java.sql.*;
import java.time.LocalDate;

public class IssueDAO {

    Connection conn = DBConnection.getConnection();

    public void createIssue(int bookId, int memberId) {
        try {
            String sql = "INSERT INTO issues(book_id, member_id, issue_date, status) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, bookId);
            ps.setInt(2, memberId);
            ps.setDate(3, Date.valueOf(LocalDate.now()));
            ps.setString(4, "ISSUED");

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Issue getIssueById(int issueId) {
        Issue issue = new Issue();

        try {
            String sql = "SELECT * FROM issues WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, issueId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                issue.setId(rs.getInt("id"));
                issue.setBookId(rs.getInt("book_id"));
                issue.setMemberId(rs.getInt("member_id"));
                issue.setIssueDate(rs.getDate("issue_date").toLocalDate());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return issue;
    }

    public void updateReturnDate(int issueId, LocalDate returnDate) {
        try {
            String sql = "UPDATE issues SET return_date=?, status='RETURNED' WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDate(1, Date.valueOf(returnDate));
            ps.setInt(2, issueId);

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
