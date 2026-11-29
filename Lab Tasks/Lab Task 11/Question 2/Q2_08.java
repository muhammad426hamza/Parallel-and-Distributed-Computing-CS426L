import java.util.Scanner;
 
public class Q2_08 {
    public static int octalToDecimal(String octal) {
        int decimal = 0;
        for (int i = 0; i < octal.length(); i++) {
            int digit = octal.charAt(i) - '0';
            decimal = decimal * 8 + digit;
        }
        return decimal;
    }
 
    public static String decimalToBinary(int number) {
        String answer = "";
        if (number == 0) {
            return "0";
        }
        while (number > 0) {
            int remainder = number % 2;
            answer = remainder + answer;
            number = number / 2;
        }
        return answer;
    }
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter an octal number: ");
        String octal = input.nextLine();
 
        int decimal = octalToDecimal(octal);
        System.out.println("Binary = " + decimalToBinary(decimal));

        input.close();
    }
}