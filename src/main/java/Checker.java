import myExceptions.InvalidOptionRange;

import java.util.InputMismatchException;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Checker {
    // Здесь проверка ввода опции до тех пор пока user не введет правильно --> возвращается правильная опция
    public static byte optionCheck(ResourceBundle messages) {
        byte option;
        Scanner scanner = new Scanner(System.in);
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
        scanner.close();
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


    public static void bookCheck(ResourceBundle messages, String message) {
        // Здесь ввод данных книги + проверки + изменение каталогов
        Scanner scanner = new Scanner(System.in);

        System.out.println(messages.getString("enterTitle"));
        String title = scanner.nextLine();

        System.out.println(messages.getString("enterAuthor"));
        String author = scanner.nextLine();


        System.out.println("=================");
        if (Checker.findBookCheck(title, author) != null) {
            Book.setAvailableCopiesFalse();
            Book.setUserAvailableCopiesTrue();

            Book book = Checker.findBookCheck(title, author);
            Library.deleteBook(book);
            Library.addUserBook(book);

            System.out.println(message);
        } else if (Checker.findUserBookCheck(title, author) != null) {
            System.out.println(message);
        } else {
            System.out.println(messages.getString("noBook"));
        }
        System.out.println("=================");
        scanner.close();
    }
}
