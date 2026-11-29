import java.util.Scanner;
 
public class Q1_12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double sum = 0;
 
        for (int i = 1; i <= 8; i++) {
            System.out.print("Enter number " + i + ": ");
            double number = input.nextDouble();
            sum = sum + number;
        }
 
        double average = sum / 8;
        System.out.println("\nAverage = " + average);

        input.close();
    }
}