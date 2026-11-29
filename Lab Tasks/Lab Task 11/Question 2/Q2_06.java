import java.util.Scanner;
 
public class Q2_06 {
    public static int binaryToDecimal(String binary) {
        int decimal = 0;
        for (int i = 0; i < binary.length(); i++) {
            int digit = binary.charAt(i) - '0';
            decimal = decimal * 2 + digit;
        }
        return decimal;
    }
 
    public static String decimalToOctal(int number) {
        String answer = "";
        if (number == 0) {
            return "0";
        }
        while (number > 0) {
            int remainder = number % 8;
            answer = remainder + answer;
            number = number / 8;
        }
        return answer;
    }
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a binary number: ");
        String binary = input.nextLine();
 
        int decimal = binaryToDecimal(binary);
        System.out.println("\nOctal = " + decimalToOctal(decimal));

        input.close();
    }
}