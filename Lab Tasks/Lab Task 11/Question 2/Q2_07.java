import java.util.Scanner;
 
public class Q2_07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter an octal number: ");
        String octal = input.nextLine();
 
        int decimal = 0;
        for (int i = 0; i < octal.length(); i++) {
            int digit = octal.charAt(i) - '0';
            decimal = decimal * 8 + digit;
        }
 
        System.out.println("\nDecimal = " + decimal);

        input.close();
    }
}