import java.util.Scanner;

public class Q1_03 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        int a = input.nextInt();

        System.out.print("Enter 2nd number: ");
        int b = input.nextInt();

        if (b != 0) {
            System.out.println("\nDivision of " + a + " / " + b + " = " + (a / b));
        } else {
            System.out.println("\nCannot divide by zero!!!");
        }

        input.close();
    }
}