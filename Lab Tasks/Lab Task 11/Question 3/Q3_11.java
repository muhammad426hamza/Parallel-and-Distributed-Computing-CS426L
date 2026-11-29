import java.util.Scanner;
 
public class Q3_11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter x: ");
        int x = input.nextInt();
        System.out.print("Enter y: ");
        int y = input.nextInt();
        System.out.print("Enter p: ");
        int p = input.nextInt();
 
        int count = 0;
        if (p != 0) {
            for (int i = x; i <= y; i++) {
                if (i % p == 0) {
                    System.out.print(i + " ");
                    count++;
                }
            }
            System.out.println("\nTotal numbers = " + count);
        } else {
            System.out.println("p cannot be zero.");
        }

        input.close();
    }
}