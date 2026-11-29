import java.util.Scanner;
 
public class Q2_04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a binary number: ");
        String binary = input.nextLine();
 
        int decimal = 0;
        for (int i = 0; i < binary.length(); i++) {
            int digit = binary.charAt(i) - '0';
            decimal = decimal * 2 + digit;
        }
 
        System.out.println("Decimal = " + decimal);

        input.close();
    }
}