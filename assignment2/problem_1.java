



// Question no 1

import java.util.*;

public class problem_1 {

    public static void checkArmstrong(int num) {

        int digit = 0;
        int numb = num;
        int numb1 = num;

        while (numb > 0) {
            digit++;
            numb /= 10;
        }

        int calc = 0;

        while (numb1 > 0) {
            int d = numb1 % 10;
            calc += (int) Math.pow(d, digit);
            numb1 /= 10;
        }

        System.out.println("Calculated: " + calc);
        System.out.println("Original: " + num);

        if (calc == num) {
            System.out.println("Number is an Armstrong number");
        } else {
            System.out.println("Number is not an Armstrong number");
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        checkArmstrong(num);
    }
}