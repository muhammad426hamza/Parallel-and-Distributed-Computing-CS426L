import java.util.Scanner;
 
public class Q3_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a string with even length: ");
        String text = input.nextLine();
 
        if (text.length() % 2 == 0) {
            String firstHalf = text.substring(0, text.length() / 2);
            System.out.println("First half: " + firstHalf);
        } else {
            System.out.println("Please enter a string with even length.");
        }

        input.close();
    }
}