import java.util.Scanner;
 
public class Q1_15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter first number: ");
        int a = input.nextInt();
 
        System.out.print("Enter second number: ");
        int b = input.nextInt();
 
        System.out.println("\nBefore swapping: a = " + a + ", b = " + b);
 
        int temp = a;
        a = b;
        b = temp;
 
        System.out.println("After swapping: a = " + a + ", b = " + b);
        
        input.close();
    }
}