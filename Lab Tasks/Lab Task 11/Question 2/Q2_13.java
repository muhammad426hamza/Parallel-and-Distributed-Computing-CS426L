import java.util.Scanner;
 
public class Q2_13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter first number: ");
        int a = input.nextInt();
 
        System.out.print("Enter second number: ");
        int b = input.nextInt();
 
        if (a != b) {
            System.out.println(a + " is not equal to " + b);
        } else {
            System.out.println(a + " is equal to " + b);
        }
 
        if (a < b) {
            System.out.println(a + " is less than " + b);
        } else {
            System.out.println(a + " is not less than " + b);
        }
 
        if (a <= b) {
            System.out.println(a + " is less than or equal to " + b);
        } else {
            System.out.println(a + " is greater than " + b);
        }
 
        if (a > b) {
            System.out.println(a + " is greater than " + b);
        } else {
            System.out.println(a + " is not greater than " + b);
        }
 
        if (a >= b) {
            System.out.println(a + " is greater than or equal to " + b);
        } else {
            System.out.println(a + " is less than " + b);
        }

        input.close();
    }
}