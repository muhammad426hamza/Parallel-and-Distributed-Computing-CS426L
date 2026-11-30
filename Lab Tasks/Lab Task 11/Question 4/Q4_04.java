import java.util.Scanner;
 
public class Q4_04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter array size: ");
        int n = input.nextInt();
 
        int even = 0;
        int odd = 0;
 
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            int number = input.nextInt();
 
            if (number % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
 
        System.out.println("Even elements = " + even);
        System.out.println("Odd elements = " + odd);
        
        input.close();
    }
}