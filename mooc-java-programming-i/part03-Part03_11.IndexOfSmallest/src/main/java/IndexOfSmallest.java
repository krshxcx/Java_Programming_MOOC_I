
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOfSmallest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        // implement here a program that reads user input
        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            // until the user enters 9999
            if (input == 9999) {
                break;
            }
            list.add(input);
        }
        int smallest = list.get(0);
        for (int i=0;i<list.size();i++){
            int number = list.get(i);
            if ( number < smallest){
                smallest = number;
            }
        }
        System.out.println("Smallest number: "+ smallest);
        for (int i = 0;i<list.size();i++){
            if(list.get(i).equals(smallest)){
                System.out.println("Found at index: " + i);
            }
        }
        
    }
}
