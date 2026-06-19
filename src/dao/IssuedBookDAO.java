package dao;

import java.sql.*;

public class IssuedBookDAO {

    Connection con;

    public IssuedBookDAO() {
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library_db",
                    "root",
                    "Deekshi@123"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    public void issueBook(int bookId, int memberId) {

        try {

            // 🔥 START TRANSACTION
            con.setAutoCommit(false);

            // =========================
            // STEP 0: Prevent duplicate issue
            // =========================
            String checkSql = "SELECT * FROM issued_books WHERE book_id=? AND member_id=? AND return_date IS NULL";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, bookId);
            checkPs.setInt(2, memberId);

            ResultSet checkRs = checkPs.executeQuery();

            if (checkRs.next()) {
                System.out.println("❌ Book already issued to this member");
                con.rollback();
                return;
            }

            // =========================
            // STEP 1: Check quantity
            // =========================
            String sql = "SELECT quantity FROM books WHERE book_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int quantity = rs.getInt("quantity");

                if (quantity == 0) {
                    System.out.println("❌ Book Not Available");
                    con.rollback();
                    return;
                }

                // =========================
                // STEP 2: Reduce quantity
                // =========================
                String updateSql = "UPDATE books SET quantity = quantity - 1 WHERE book_id = ?";
                PreparedStatement updatePs = con.prepareStatement(updateSql);
                updatePs.setInt(1, bookId);
                updatePs.executeUpdate();

                // =========================
                // STEP 3: Insert issue record
                // =========================
                String insertSql = "INSERT INTO issued_books (book_id, member_id, issue_date) VALUES (?, ?, CURDATE())";
                PreparedStatement insertPs = con.prepareStatement(insertSql);
                insertPs.setInt(1, bookId);
                insertPs.setInt(2, memberId);
                insertPs.executeUpdate();

                // 🔥 SUCCESS → COMMIT
                con.commit();

                System.out.println("✅ Book Issued Successfully!");

            } else {
                System.out.println("❌ Invalid Book ID");
                con.rollback();
            }

        } catch (Exception e) {

            try {
                // ❌ ERROR → ROLLBACK
                con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }

    // =========================
    // VIEW ISSUED BOOKS (JOIN)
    // =========================
    public void viewIssuedBooks() {

        try {

            String sql = """
                SELECT i.issue_id, m.name, b.title, i.issue_date, i.return_date
                FROM issued_books i
                JOIN members m ON i.member_id = m.member_id
                JOIN books b ON i.book_id = b.book_id
            """;

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("issue_id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("title") + " | " +
                                rs.getDate("issue_date") + " | " +
                                rs.getDate("return_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // RETURN BOOK
    // =========================
    public void returnBook(int issueId) {

        try {

            // get book_id first
            String getSql = "SELECT book_id FROM issued_books WHERE issue_id = ?";
            PreparedStatement getPs = con.prepareStatement(getSql);
            getPs.setInt(1, issueId);

            ResultSet rs = getPs.executeQuery();

            if (rs.next()) {

                int bookId = rs.getInt("book_id");

                // update return date
                String returnSql = "UPDATE issued_books SET return_date = CURDATE() WHERE issue_id = ?";
                PreparedStatement returnPs = con.prepareStatement(returnSql);
                returnPs.setInt(1, issueId);
                returnPs.executeUpdate();

                // increase quantity back
                String updateBookSql = "UPDATE books SET quantity = quantity + 1 WHERE book_id = ?";
                PreparedStatement bookPs = con.prepareStatement(updateBookSql);
                bookPs.setInt(1, bookId);
                bookPs.executeUpdate();

                System.out.println("✅ Book Returned Successfully!");

            } else {
                System.out.println("❌ Invalid Issue ID");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
