public class Book {
    private String title;
    private String author;
    private static int availableCopies = 0;
    private static int userAvailableCopies = 0;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book{title = '" + this.getTitle() + "', author = '" + this.getAuthor() + "'}";
    }

    //Getters + Setters
    public static void setAvailableCopiesTrue() {
        availableCopies++;
    }

    public static void setAvailableCopiesFalse() {
        availableCopies--;
    }

    public static int getAvailableCopies() {
        return availableCopies;
    }

    public static void setUserAvailableCopiesTrue() {
        userAvailableCopies++;
    }

    public static void setUserAvailableCopiesFalse() {
        userAvailableCopies--;
    }

    public static int getUserAvailableCopies() {
        return userAvailableCopies;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return this.author;
    }


}
