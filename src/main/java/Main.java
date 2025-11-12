import java.util.Locale;
import java.util.ResourceBundle;

public class Main {
    // Создаем переменную где будут храниться все текстовые сообщения
    private static final ResourceBundle messages = ResourceBundle.getBundle("messages",
            new Locale("ru"));

    public static void main(String[] args) {
        System.out.println(messages.getString("welcome"));

        while (true){
            System.out.println(messages.getString("home"));
            byte option = 0;
            option = Checker.optionCheck(messages, option);
            break;
        }
    }
}