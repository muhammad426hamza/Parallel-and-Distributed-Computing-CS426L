import java.util.Scanner;
 
public class Q3_12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a sentence: ");
        String text = input.nextLine();
 
        String answer = "";
        boolean newWord = true;
 
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
 
            if (ch == ' ') {
                answer = answer + ch;
                newWord = true;
            } else if (newWord) {
                answer = answer + Character.toUpperCase(ch);
                newWord = false;
            } else {
                answer = answer + ch;
            }
        }
 
        System.out.println("Result: " + answer);

        input.close();
    }
}