




// Question no 3
import java.util.*;

public class problem_2{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :-");
        int num = sc.nextInt();

        int n = num;

        int digit = n % 10;

        if(digit == 7 || num % 7 == 0){
            System.out.println("NUmber is a Buzz number");
        }else{
            System.out.println("Number is not a Buzz number");
        }
        
    }
}