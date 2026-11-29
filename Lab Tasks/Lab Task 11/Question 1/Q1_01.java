import java.util.Scanner;

public class Q1_01 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.println("Hello, " + name + "!");
        input.close();
    }
}