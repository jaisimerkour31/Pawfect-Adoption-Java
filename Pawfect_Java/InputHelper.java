import java.util.Scanner;

public class InputHelper {
    public static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.nextLine();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    public static String readText(Scanner sc, String message) {
        System.out.print(message);
        return sc.nextLine();
    }
}
