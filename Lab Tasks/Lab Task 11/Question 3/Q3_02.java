import java.util.Scanner;
 
public class Q3_02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Input a one-digit number: ");
        int n = input.nextInt();
 
        int nn = n * 10 + n;
        int nnn = n * 100 + n * 10 + n;
        int sum = n + nn + nnn;
 
        System.out.println(n + " + " + nn + " + " + nnn + " = " + sum);

        input.close();
    }
}