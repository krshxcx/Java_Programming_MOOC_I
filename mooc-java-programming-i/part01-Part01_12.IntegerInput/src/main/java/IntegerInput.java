import java.util.Scanner;

public class IntegerInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // First print
        System.out.println("Give a number:");

        // Then read safely
        String input = scanner.nextLine();   // read as string
        int num = Integer.parseInt(input);   // convert to integer

        // Then print
        System.out.println("You gave the number " + num);
    }
}
