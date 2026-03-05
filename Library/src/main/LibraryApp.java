package main;

import service.LibraryService;
import model.*;

import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {

        LibraryService service = new LibraryService();
        Scanner sc = new Scanner(System.in);
        while (true) {

            System.out.println("\n1.Add Book");
            System.out.println("2.Register Member");
            System.out.println("3.Borrow Book");
            System.out.println("4.Return Book");
            System.out.println("5.Search Book");
            System.out.println("6.Member Report");
            System.out.println("7.Book Report");
            System.out.println("8.Top Borrowers");
            System.out.println("9.Exit");

            int choice = sc.nextInt();
            switch (choice) {

                case 1:
                    System.out.print("Book ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title:");
                    String title = sc.nextLine();
                    System.out.print("Author:");
                    String author = sc.nextLine();
                    System.out.print("Copies:");
                    int copies = sc.nextInt();

                    service.addBook(new Book(id, title, author, copies));
                    break;
                case 2:
                    System.out.print("Member ID:");
                    int mid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name:");
                    String name = sc.nextLine();

                    service.registerMember(new Member(mid, name));
                    break;
                case 3:
                    System.out.print("Book ID:");
                    int bid = sc.nextInt();
                    System.out.print("Member ID:");
                    int memid = sc.nextInt();

                    service.borrowBook(bid, memid);
                    break;
                case 4:
                    System.out.print("Book ID:");
                    int rb = sc.nextInt();
                    System.out.print("Member ID:");
                    int rm = sc.nextInt();

                    service.returnBook(rb, rm);
                    break;
                case 5:
                    sc.nextLine();
                    System.out.print("Keyword:");
                    String key = sc.nextLine();

                    service.searchBook(key);
                    break;
                case 6:
                    System.out.print("Member ID:");
                    service.memberReport(sc.nextInt());
                    break;
                case 7:
                    System.out.print("Book ID:");
                    service.bookReport(sc.nextInt());
                    break;
                case 8:
                    service.topBorrowers();
                    break;
                case 9:
                    System.exit(0);
            }
        }
    }
}