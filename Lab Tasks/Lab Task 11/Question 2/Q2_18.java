import java.util.Scanner;
 
public class Q2_18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a sentence: ");
        String text = input.nextLine();
 
        int letters = 0;
        int spaces = 0;
        int numbers = 0;
        int others = 0;
 
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
 
            if (Character.isLetter(ch)) {
                letters++;
            } else if (ch == ' ') {
                spaces++;
            } else if (Character.isDigit(ch)) {
                numbers++;
            } else {
                others++;
            }
        }
 
        System.out.println("Letters = " + letters);
        System.out.println("Spaces = " + spaces);
        System.out.println("Numbers = " + numbers);
        System.out.println("Other characters = " + others);

        input.close();
    }
}