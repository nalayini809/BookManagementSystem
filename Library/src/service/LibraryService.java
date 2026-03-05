package service;

import model.*;
import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LibraryService {

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<BorrowRecord> records = new ArrayList<>();

    public void addBook(Book book) {
        for (Book b : books) {
            if (b.getBookId() == book.getBookId()) {
                System.out.println("Book ID already exists.");
                return;
            }
        }
        books.add(book);
        System.out.println("Book added successfully.");
    }
    public void registerMember(Member member) {
        for (Member m : members) {
            if (m.getMemberId() == member.getMemberId()) {
                System.out.println("Member ID already exists.");
                return;
            }
        }
        members.add(member);
        System.out.println("Member registered.");
    }
    public void borrowBook(int bookId, int memberId) {

        Book book = null;
        Member member = null;

        for (Book b : books)
            if (b.getBookId() == bookId)
                book = b;
        for (Member m : members)
            if (m.getMemberId() == memberId)
                member = m;
        if (book == null || member == null) {
            System.out.println("Book or Member not found.");
            return;
        }
        int count = 0;
        for (BorrowRecord r : records)
            if (r.getMemberId() == memberId)
                count++;
        if (count >= 3) {
            System.out.println("Member already borrowed 3 books.");
            return;
        }
        if (book.getAvailableCopies() == 0) {
            System.out.println("No copies available.");
            return;
        }
        records.add(new BorrowRecord(bookId, memberId));
        book.decreaseCopy();
        member.incrementBorrow();

        System.out.println("Book borrowed successfully.");
    }
    public void returnBook(int bookId, int memberId) {

        BorrowRecord record = null;
        for (BorrowRecord r : records)
            if (r.getBookId() == bookId && r.getMemberId() == memberId)
                record = r;
        if (record == null) {
            System.out.println("Borrow record not found.");
            return;
        }
        LocalDate today = LocalDate.now();
        long overdue = ChronoUnit.DAYS.between(record.getDueDate(), today);

        if (overdue > 0) {
            System.out.println("Fine: Rs." + overdue * 2);
        } else {
            System.out.println("No fine.");
        }
        for (Book b : books)
            if (b.getBookId() == bookId)
                b.increaseCopy();
        records.remove(record);
        System.out.println("Book returned.");
    }
    public void searchBook(String keyword) {

        keyword = keyword.toLowerCase();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword) ||
                b.getAuthor().toLowerCase().contains(keyword)) {

                System.out.println(b);
            }  }
    }
    public void memberReport(int memberId) {
        for (BorrowRecord r : records) {
            if (r.getMemberId() == memberId) {
                System.out.println("BookID: " + r.getBookId()
                        + " Borrow: " + r.getBorrowDate()
                        + " Due: " + r.getDueDate());
            }    }
    }
    public void bookReport(int bookId) {
        for (BorrowRecord r : records) {
            if (r.getBookId() == bookId) {
                System.out.println("Borrowed by Member: " + r.getMemberId());
            } }
    }
    public void topBorrowers() {
        members.sort((a, b) -> b.getTotalBorrowed() - a.getTotalBorrowed());
        for (Member m : members) {
            System.out.println(m.getName() + " -> " + m.getTotalBorrowed());
        } }
}