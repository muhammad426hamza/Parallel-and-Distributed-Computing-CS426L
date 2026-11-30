import java.util.Scanner;
 
public class Q3_18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter array size (at least 1): ");
        int n = input.nextInt();
 
        if (n >= 1) {
            int numbers[] = new int[n];
 
            for (int i = 0; i < n; i++) {
                System.out.print("Enter element " + (i + 1) + ": ");
                numbers[i] = input.nextInt();
            }
 
            int largest = numbers[0];
            int middle = numbers[n / 2];
            int last = numbers[n - 1];
 
            if (middle > largest) {
                largest = middle;
            }
            if (last > largest) {
                largest = last;
            }
 
            System.out.println("Largest element = " + largest);
        } else {
            System.out.println("Array size must be at least 1.");
        }

        input.close();
    }
}