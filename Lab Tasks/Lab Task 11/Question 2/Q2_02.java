import java.util.Scanner;
 
public class Q2_02 {
    public static int binaryToDecimal(String binary) {
        int decimal = 0;
        for (int i = 0; i < binary.length(); i++) {
            int digit = binary.charAt(i) - '0';
            decimal = decimal * 2 + digit;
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
 
        System.out.print("Enter first binary number: ");
        String first = input.nextLine();
 
        System.out.print("Enter second binary number: ");
        String second = input.nextLine();
 
        int a = binaryToDecimal(first);
        int b = binaryToDecimal(second);
 
        System.out.println("\nAddition in binary = " + decimalToBinary(a + b));
        System.out.println("Multiplication in binary = " + decimalToBinary(a * b));

        input.close();
    }
}