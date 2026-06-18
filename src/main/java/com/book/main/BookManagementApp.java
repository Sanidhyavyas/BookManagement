package com.book.main;

import java.util.List;
import java.util.Scanner;

import com.book.dao.BookDAO;
import com.book.dao.BookDAOImpl;
import com.book.entity.Book;

public class BookManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAOImpl();

        while (true) {

            System.out.println("\n===== BOOK MANAGEMENT SYSTEM =====");
            System.out.println("1. Show All Books");
            System.out.println("2. Add New Book");
            System.out.println("3. Edit Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Get Book By ID");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                List<Book> books = dao.getAllBooks();

                if (books.isEmpty()) {
                    System.out.println("No Books Found!");
                } else {

                    System.out.println("\nID\tNAME\tAUTHOR\tPRICE");

                    for (Book b : books) {

                        System.out.println(
                                b.getBookId() + "\t"
                                + b.getName() + "\t"
                                + b.getAuthor() + "\t"
                                + b.getPrice());
                    }
                }

                break;

            case 2:

                sc.nextLine();

                System.out.print("Enter Book Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Author Name: ");
                String author = sc.nextLine();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                Book newBook = new Book(name, author, price);

                dao.addBook(newBook);

                System.out.println("Book Added Successfully!");

                break;

            case 3:

                System.out.print("Enter Book ID: ");
                int updateId = sc.nextInt();

                Book updateBook = dao.getBookById(updateId);

                if (updateBook != null) {

                    sc.nextLine();

                    System.out.print("Enter New Book Name: ");
                    updateBook.setName(sc.nextLine());

                    System.out.print("Enter New Author Name: ");
                    updateBook.setAuthor(sc.nextLine());

                    System.out.print("Enter New Price: ");
                    updateBook.setPrice(sc.nextDouble());

                    dao.updateBook(updateBook);

                    System.out.println("Book Updated Successfully!");

                } else {

                    System.out.println("Book Not Found!");
                }

                break;

            case 4:

                System.out.print("Enter Book ID to Delete: ");
                int deleteId = sc.nextInt();

                dao.deleteBook(deleteId);

                System.out.println("Book Deleted Successfully!");

                break;

            case 5:

                System.out.print("Enter Book ID: ");
                int searchId = sc.nextInt();

                Book book = dao.getBookById(searchId);

                if (book != null) {

                    System.out.println("\nBook Details");
                    System.out.println("ID     : " + book.getBookId());
                    System.out.println("Name   : " + book.getName());
                    System.out.println("Author : " + book.getAuthor());
                    System.out.println("Price  : " + book.getPrice());

                } else {

                    System.out.println("Book Not Found!");
                }

                break;

            case 6:

                System.out.println("Thank You!");
                sc.close();
                System.exit(0);

            default:

                System.out.println("Invalid Choice!");
            }
        }
    }
}