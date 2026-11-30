import java.util.Scanner;
 
public class Q2_03 {
    public static String convert(int number, int base) {
        String digits = "0123456789ABCDEF";
        String answer = "";
 
        if (number == 0) {
            return "0";
        }
 
        while (number > 0) {
            int remainder = number % base;
            answer = digits.charAt(remainder) + answer;
            number = number / base;
        }
 
        return answer;
    }
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();
 
        System.out.println("Binary = " + convert(number, 2));
        System.out.println("Octal = " + convert(number, 8));
        System.out.println("Hexadecimal = " + convert(number, 16));

        input.close();
    }
}