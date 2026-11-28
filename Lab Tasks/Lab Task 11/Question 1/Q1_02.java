import java.util.Scanner;

public class Q1_02 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        int a = input.nextInt();

        System.out.print("Enter 2nd number: ");
        int b = input.nextInt();

        int sum = a + b;
        System.out.println("Sum = " + sum);
        input.close();
    }
}
