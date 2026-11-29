import java.util.Scanner;
 
public class Q4_02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String words[] = {"Zero", "One", "Two", "Three", "Four",
                "Five", "Six", "Seven", "Eight", "Nine"};
 
        System.out.print("Enter an integer: ");
        int number = Math.abs(input.nextInt());
 
        int sum = 0;
        int temp = number;
        while (temp > 0) {
            sum = sum + temp % 10;
            temp = temp / 10;
        }
 
        System.out.println("Sum of digits = " + sum);
        System.out.print("In English: ");
 
        String result = String.valueOf(sum);
        for (int i = 0; i < result.length(); i++) {
            int digit = result.charAt(i) - '0';
            System.out.print(words[digit] + " ");
        }
        System.out.println();

        input.close();
    }
}