

public class FromOneToParameter {

    public static void main(String[] args) {
        printUntilNumber(5);

    }
    public static void printUntilNumber(int num){
        int i = 0;
        while (i < num ){
            System.out.println(i+1);
            i++;
        }

    }

}
