import java.util.Scanner;
 
public class Q2_14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
 
        number = Math.abs(number);
        int sum = 0;
 
        while (number > 0) {
            int digit = number % 10;
            sum = sum + digit;
            number = number / 10;
        }
 
        System.out.println("Sum of digits = " + sum);

        input.close();
    }
}