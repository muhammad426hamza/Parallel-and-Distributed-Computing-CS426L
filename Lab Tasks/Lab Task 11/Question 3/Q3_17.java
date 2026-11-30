import java.util.Scanner;
 
public class Q3_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter array size (at least 1): ");
        int n = input.nextInt();
 
        if (n >= 1) {
            int original[] = new int[n];
            int newArray[] = new int[n];
 
            for (int i = 0; i < n; i++) {
                System.out.print("Enter element " + (i + 1) + ": ");
                original[i] = input.nextInt();
                newArray[i] = original[i];
            }
 
            int temp = newArray[0];
            newArray[0] = newArray[n - 1];
            newArray[n - 1] = temp;
 
            System.out.print("Original array: ");
            for (int i = 0; i < n; i++) {
                System.out.print(original[i] + " ");
            }
 
            System.out.print("\nNew array: ");
            for (int i = 0; i < n; i++) {
                System.out.print(newArray[i] + " ");
            }
        } else {
            System.out.println("Array size must be at least 1.");
        }

        input.close();
    }
}