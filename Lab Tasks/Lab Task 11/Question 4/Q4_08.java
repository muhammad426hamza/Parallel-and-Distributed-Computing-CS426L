import java.util.Scanner;
 
public class Q4_08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Input a positive number: ");
        double number = input.nextDouble();
 
        if (number >= 0) {
            System.out.println("Square root of " + number + " is: " + Math.sqrt(number));
        } else {
            System.out.println("Please enter a non-negative number.");
        }

        input.close();
    }
}