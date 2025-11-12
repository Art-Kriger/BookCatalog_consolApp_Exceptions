import myExceptions.InvalidOptionRange;

import java.util.InputMismatchException;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Checker {
    // Здесь проверка ввода опции до тех пор пока user не введет правильно --> возвращается правильная опция
    public static byte optionCheck(ResourceBundle messages, Scanner scanner) {
        byte option;
        while (true) {
            try {
                option = scanner.nextByte();
                if (option > 0 && option < 6) break;
                else throw new InvalidOptionRange();
            } catch (InputMismatchException ex) {
                System.out.println(messages.getString("InputMismatchException"));

            } catch (InvalidOptionRange ex) {
                System.out.println(messages.getString("InvalidOptionRange"));
            } finally {
                scanner.nextLine();
            }
        }
        return option;
    }

    // Проверка есть ли книга в catalog
    public static Book findBookCheck(String title, String author) {
        for (Book book : Library.getCatalog()) {
            if (book.getTitle().equals(title) && book.getAuthor().equals(author)) {
                return book;
            }
        }
        return null;
    }

    // Проверка есть ли книга в userCatalog
    public static Book findUserBookCheck(String title, String author) {
        for (Book book : Library.getUserCatalog()) {
            if (book.getTitle().equals(title) && book.getAuthor().equals(author)) {
                return book;
            }
        }
        return null;
    }


    public static void bookCheckToRent(ResourceBundle messages, Scanner scanner) {
        // Здесь ввод данных книги + проверки + изменение каталогов (Чтобы арендовать)
        System.out.println(messages.getString("enterTitle"));
        String title = scanner.nextLine();

        System.out.println(messages.getString("enterAuthor"));
        String author = scanner.nextLine();


        System.out.println("=================");
        // Проверка на наличие книги в общем каталоге и каталоге арендованных книг
        if (Checker.findBookCheck(title, author) != null) {
            Book.setAvailableCopiesFalse();
            Book.setUserAvailableCopiesTrue();

            Book book = Checker.findBookCheck(title, author);
            Library.deleteBook(book);
            Library.addUserBook(book);

            System.out.println(messages.getString("rentedSuccessfully"));
        } else if (Checker.findUserBookCheck(title, author) != null) {
            System.out.println(messages.getString("isAlreadyRented"));
        } else {
            System.out.println(messages.getString("noBook"));
        }
        System.out.println("=================");
    }

    public static void bookCheckToCatalog(ResourceBundle messages, Scanner scanner) {
        // Здесь ввод данных книги + проверки + изменение каталогов (чтобы вернуть книгу)
        System.out.println(messages.getString("enterTitle"));
        String title = scanner.nextLine();

        System.out.println(messages.getString("enterAuthor"));
        String author = scanner.nextLine();


        System.out.println("=================");
        // Проверка на наличие книги в общем каталоге и каталоге арендованных книг
        if (Checker.findBookCheck(title, author) != null) {
            System.out.println(messages.getString("isAlreadyCatalog"));
        } else if (Checker.findUserBookCheck(title, author) != null) {
            Book.setAvailableCopiesTrue();
            Book.setUserAvailableCopiesFalse();

            Book book = Checker.findUserBookCheck(title, author);
            Library.addBook(book);
            Library.deleteUserBook(book);
            System.out.println(messages.getString("returnBookSuccessfully"));
        } else {
            System.out.println(messages.getString("noBook"));
        }
        System.out.println("=================");
    }
}