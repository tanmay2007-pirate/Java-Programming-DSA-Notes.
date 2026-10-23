
// Question no 2
import java.util.*;

public class problem_3 {

    public static void checkAutomorphic(int num) {

        int temp = num;
        int digits = 0;

        
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

    
        int power = (int) Math.pow(10, digits);

        int square = num * num;

        
        if (square % power == num) {
            System.out.println("Automorphic Number");
        } else {
            System.out.println("Not an Automorphic Number");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        checkAutomorphic(num);
    }
}
