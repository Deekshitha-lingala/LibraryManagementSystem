package service;

import dao.BookDAO;
import dao.IssueDAO;
import model.Issue;

import java.time.LocalDate;

public class IssueService {

    BookDAO bookDAO = new BookDAO();
    IssueDAO issueDAO = new IssueDAO();

    // 1. ISSUE BOOK
    public void issueBook(int bookId, int memberId) {

        // check availability
        if (!bookDAO.isAvailable(bookId)) {
            System.out.println("❌ Book already issued!");
            return;
        }

        issueDAO.createIssue(bookId, memberId);
        bookDAO.updateStatus(bookId, "ISSUED");

        System.out.println("✅ Book issued successfully!");
    }

    // 2. RETURN BOOK
    public void returnBook(int issueId, int bookId) {

        Issue issue = issueDAO.getIssueById(issueId);

        if (issue == null || issue.getIssueDate() == null) {
            System.out.println("❌ Invalid issue record!");
            return;
        }

        LocalDate issueDate = issue.getIssueDate();
        LocalDate returnDate = LocalDate.now();

        int fine = FineCalculator.calculateFine(issueDate, returnDate);

        issueDAO.updateReturnDate(issueId, returnDate);
        bookDAO.updateStatus(bookId, "AVAILABLE");

        System.out.println("✅ Book returned successfully!");
        System.out.println("💰 Fine = ₹" + fine);
    }
}