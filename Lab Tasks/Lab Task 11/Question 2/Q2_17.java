import java.util.Scanner;
 
public class Q2_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a sentence: ");
        String text = input.nextLine();
 
        String reverse = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reverse = reverse + text.charAt(i);
        }
 
        System.out.println("Reverse string: " + reverse);

        input.close();
    }
}