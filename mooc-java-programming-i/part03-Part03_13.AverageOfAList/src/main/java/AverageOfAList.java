import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfAList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        // Input phase
        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            if (input == -1) {
                break;
            }
            list.add(input);
        }

        // Calculate sum AFTER input is done
        int sum = 0;
        for (int i : list) {
            sum += i;
        }

        // Avoid division issues
        double average = (double) sum / list.size();

        System.out.println("Average: " + average);
    }
}