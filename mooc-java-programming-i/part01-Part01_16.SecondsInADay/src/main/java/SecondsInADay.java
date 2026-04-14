import java.util.Scanner;

public class SecondsInADay {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Ask the user for the number of days
        System.out.println("How many days would you like to convert to seconds?");
        
        // 2. Read the user input and convert it to an integer
        int days = Integer.valueOf(scanner.nextLine());

        // 3. Calculate the seconds (1 day = 24 * 60 * 60 = 86400 seconds)
        int seconds = days * 86400;

        // 4. Print the result
        System.out.println(seconds);
    }
}
