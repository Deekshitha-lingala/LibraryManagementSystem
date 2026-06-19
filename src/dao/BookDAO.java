package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookDAO {

    private Connection conn;

    public BookDAO() {
        this.conn = DBConnection.getConnection();
    }

    // =====================================================
    // ✅ 1. ADD BOOK
    // =====================================================
    public void addBook(String title, String author, int quantity) {

        String sql = "INSERT INTO books (title, author, quantity) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, quantity);

            ps.executeUpdate();
            System.out.println("✅ Book Added Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // ✅ 2. VIEW BOOKS
    // =====================================================
    public void viewBooks() {

        String sql = "SELECT * FROM books";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- BOOK LIST ---");

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("book_id") +
                                " | Title: " + rs.getString("title") +
                                " | Author: " + rs.getString("author") +
                                " | Quantity: " + rs.getInt("quantity")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // ✅ 3. UPDATE BOOK QUANTITY
    // =====================================================
    public void updateBookQuantity(int id, int quantity) {

        String sql = "UPDATE books SET quantity = ? WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Book Quantity Updated!");
            } else {
                System.out.println("❌ Book Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // ✅ 4. DELETE BOOK
    // =====================================================
    public void deleteBook(int id) {

        String sql = "DELETE FROM books WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("🗑 Book Deleted Successfully!");
            } else {
                System.out.println("❌ Book Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // ✅ 5. CHECK AVAILABILITY (OPTIONAL BUT USEFUL)
    // =====================================================
    public boolean isAvailable(int bookId) {

        String sql = "SELECT quantity FROM books WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("quantity") > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // =====================================================
    // ✅ 6. ISSUE BOOK
    // =====================================================
    public boolean issueBook(int bookId) {

        String sql = "UPDATE books SET quantity = quantity - 1 WHERE id = ? AND quantity > 0";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // =====================================================
    // ✅ 7. RETURN BOOK
    // =====================================================
    public boolean returnBook(int bookId) {

        String sql = "UPDATE books SET quantity = quantity + 1 WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // =====================================================
    // ✅ 8. CHECK BOOK EXISTS
    // =====================================================
    public boolean bookExists(int bookId) {

        String sql = "SELECT id FROM books WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            return ps.executeQuery().next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ✅ Update Book Status (Active / Inactive)
    public void updateStatus(int bookId, String status) {

        String sql = "UPDATE books SET status = ? WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Status Updated!");
            } else {
                System.out.println("❌ Book Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}