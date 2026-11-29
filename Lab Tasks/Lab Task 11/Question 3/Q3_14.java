import java.util.Scanner;
 
public class Q3_14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a word: ");
        String word = input.nextLine();
 
        String reverse = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reverse = reverse + word.charAt(i);
        }
 
        System.out.println("Reversed word: " + reverse);

        input.close();
    }
}