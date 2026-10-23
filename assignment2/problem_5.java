
import java.util.*;

public class problem_5 {

    public static boolean isNeon(int num) {

        int square = num * num;
        int sum = 0;
        while (square > 0) {
            int digit = square % 10;
            sum += digit;
            square /= 10;
        }
        return sum == num;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to check: ");
        int num = sc.nextInt();

        if (isNeon(num)) {
            System.out.println(num + " is a Neon number");
        } else {
            System.out.println(num + " is not a Neon number");
        }

        System.out.print("\nEnter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        System.out.println("Neon numbers between " + start + " and " + end + " are:");

        for (int i = start; i <= end; i++) {

            if (isNeon(i)) {
                System.out.println(i);
            }
        }
    }
}