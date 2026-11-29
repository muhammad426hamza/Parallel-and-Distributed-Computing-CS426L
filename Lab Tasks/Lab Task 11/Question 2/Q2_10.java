import java.util.Scanner;
 
public class Q2_10 {
    public static int hexadecimalToDecimal(String hexadecimal) {
        int decimal = 0;
        hexadecimal = hexadecimal.toUpperCase();
 
        for (int i = 0; i < hexadecimal.length(); i++) {
            char ch = hexadecimal.charAt(i);
            int digit;
            if (ch >= '0' && ch <= '9') {
                digit = ch - '0';
            } else {
                digit = ch - 'A' + 10;
            }
            decimal = decimal * 16 + digit;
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
 
        System.out.print("Enter a hexadecimal number: ");
        String hexadecimal = input.nextLine();
 
        int decimal = hexadecimalToDecimal(hexadecimal);
        System.out.println("Binary = " + decimalToBinary(decimal));

        input.close();
    }
}