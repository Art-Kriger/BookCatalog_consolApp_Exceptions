import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Main {
    // Создаем переменную где будут храниться все текстовые сообщения
    private static final ResourceBundle messages = ResourceBundle.getBundle("messages",
            new Locale("ru"));

    // Создаем единый сканнер
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println(messages.getString("welcome"));

        //Начало работы приложения
        while (true) {
            System.out.println(messages.getString("home"));
            byte option = Checker.optionCheck(messages, scanner);
            optionManager(option);
        }
    }

    public static void optionManager(byte option) {
        if (option == 1) {
            //Здесь проверки на наличие элементов в каталогах и последующий вывод книг
            System.out.println("=================");
            if (Book.getAvailableCopies() > 0) {
                System.out.println(messages.getString("catalogQuantityTrue") + Book.getAvailableCopies());
                System.out.println("-----------------");
                Library.showCatalog();
            } else {
                System.out.println(messages.getString("catalogQuantityFalse"));
            }

            if (Book.getUserAvailableCopies() != 0) {
                System.out.println("-----------------");
                System.out.println(messages.getString("userCatalogQuantity") + Book.getUserAvailableCopies());
                System.out.println("-----------------");
                Library.showUserCatalog();
            }
            System.out.println("=================");
        } else if (option == 2) {
            // Здесь работа с добавлением Арендной книги
            Checker.bookCheckToRent(messages, scanner);
        } else if (option == 3) {
            // Здесь работа с Возвратом арендной книни
            Checker.bookCheckToCatalog(messages, scanner);
        } else if (option == 4) {
            // Здесь добавление новой книни в каталог
            System.out.println(messages.getString("enterTitle"));
            String title = scanner.nextLine();

            System.out.println(messages.getString("enterAuthor"));
            String author = scanner.nextLine();

            System.out.println("=================");
            // Проверка на наличие книги в общем каталоге и каталоге арендованных книг
            if (Checker.findBookCheck(title, author) != null) {
                System.out.println(messages.getString("isAlreadyCatalog"));
            } else if (Checker.findUserBookCheck(title, author) != null) {
                System.out.println(messages.getString("isAlreadyUserCatalog"));
            } else {
                Book.setAvailableCopiesTrue();
                Book newBook = new Book(title, author);

                Library.addBook(newBook);
                System.out.println(messages.getString("addedSuccessfully"));

            }
            System.out.println("=================");
        } else {
            System.out.println(messages.getString("goodbye"));
            System.exit(1);
        }
    }
}