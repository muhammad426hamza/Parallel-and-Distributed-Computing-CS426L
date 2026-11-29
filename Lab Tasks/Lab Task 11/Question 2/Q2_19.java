import java.util.Scanner;
 
public class Q2_19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a character: ");
        char ch = input.nextLine().charAt(0);
 
        System.out.println("The ASCII value of " + ch + " is: " + (int) ch);

        input.close();
    }
}