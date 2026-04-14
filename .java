package com.company;

import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String name, author;
    boolean isIssued;

    public Book(String name, String author) {
        this.name = name;
        this.author = author;
        this.isIssued = false;
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(String name, String author) {
        books.add(new Book(name, author));
        System.out.println("✅ Book added successfully!");
    }

    public void showBooks() {
        System.out.println("\n📚 Library Books:");
        for (Book b : books) {
            System.out.println(b.name + " by " + b.author + 
                (b.isIssued ? " (Issued)" : " (Available)"));
        }
    }

    public void issueBook(String name) {
        for (Book b : books) {
            if (b.name.equalsIgnoreCase(name)) {
                if (!b.isIssued) {
                    b.isIssued = true;
                    System.out.println("📖 Book issued!");
                } else {
                    System.out.println("❌ Already issued!");
                }
                return;
            }
        }
        System.out.println("❌ Book not found!");
    }

    public void returnBook(String name) {
        for (Book b : books) {
            if (b.name.equalsIgnoreCase(name)) {
                if (b.isIssued) {
                    b.isIssued = false;
                    System.out.println("🔁 Book returned!");
                } else {
                    System.out.println("❌ This book was not issued");
                }
                return;
            }
        }
        System.out.println("❌ Book not found!");
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Show Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    lib.addBook(name, author);
                    break;

                case 2:
                    lib.showBooks();
                    break;

                case 3:
                    System.out.print("Enter Book Name: ");
                    lib.issueBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Book Name: ");
                    lib.returnBook(sc.nextLine());
                    break;

                case 5:
                    System.out.println("👋 Exiting...");
                    return;

                default:
                    System.out.println("❌ Invalid choice");
            }
        }
    }
}