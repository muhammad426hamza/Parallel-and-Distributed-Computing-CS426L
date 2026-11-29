import java.util.Scanner;
 
public class Q3_10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter starting value: ");
        int x = input.nextInt();
 
        System.out.print("Enter ending value: ");
        int y = input.nextInt();
 
        System.out.print("Enter divisor: ");
        int p = input.nextInt();
 
        int count = 0;
        if (p != 0) {
            for (int i = x; i <= y; i++) {
                if (i % p == 0) {
                    count++;
                }
            }
            System.out.println("Count = " + count);
        } else {
            System.out.println("Divisor cannot be zero.");
        }

        input.close();
    }
}