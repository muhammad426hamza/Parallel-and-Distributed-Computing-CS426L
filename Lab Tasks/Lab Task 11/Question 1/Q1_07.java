import java.util.Scanner;
 
public class Q1_07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a number: ");
        int number = input.nextInt();
 
        for (int i = 1; i <= 13; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }

        input.close();
    }
}