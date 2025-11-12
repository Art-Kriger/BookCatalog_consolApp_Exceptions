import java.util.List;

public class Library {
    private static List<Book> catalog; // Каталог системы

    private static List<Book> userCatalog; // арендованные книги

    public static void showCatalog() {
        for (int i = 0; i < catalog.size(); i++) {
            System.out.println(i + 1 + catalog.get(i).toString());
        }
    }

    public static void showUserCatalog() {
        for (int i = 0; i < userCatalog.size(); i++) {
            System.out.println(i + 1 + userCatalog.get(i).toString());
        }
    }

    public static List<Book> getCatalog() {
        return catalog;
    }

    public static List<Book> getUserCatalog() {
        return userCatalog;
    }

    public static void addBook(Book book) {
        catalog.add(book);
    }

    public static void addUserBook(Book book) {
        userCatalog.add(book);
    }

    public static void deleteBook(Book book) {
        catalog.remove(book);
    }

    public static void deleteUserBook(Book book) {
        userCatalog.remove(book);
    }


}
