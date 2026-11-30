import java.util.Scanner;
 
public class Q3_13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a sentence: ");
        String text = input.nextLine();
 
        System.out.println("Lowercase: " + text.toLowerCase());

        input.close();
    }
}