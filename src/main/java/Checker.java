import myExceptions.InvalidOptionRange;

import java.util.InputMismatchException;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Checker {
    public static byte optionCheck(ResourceBundle messages, byte option) {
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
            }finally {
                scanner.nextLine();
            }
        }
        scanner.close();
        return option;
    }
}
