import java.util.Scanner;
 
public class Q2_05 {
    public static int binaryToDecimal(String binary) {
        int decimal = 0;
        for (int i = 0; i < binary.length(); i++) {
            int digit = binary.charAt(i) - '0';
            decimal = decimal * 2 + digit;
        }
        return decimal;
    }
 
    public static String convertToHexadecimal(int number) {
        String digits = "0123456789ABCDEF";
        String answer = "";
        if (number == 0) {
            return "0";
        }
        while (number > 0) {
            int remainder = number % 16;
            answer = digits.charAt(remainder) + answer;
            number = number / 16;
        }
        return answer;
    }
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a binary number: ");
        String binary = input.nextLine();
 
        int decimal = binaryToDecimal(binary);
        System.out.println("\nHexadecimal = " + convertToHexadecimal(decimal));

        input.close();
    }
}
