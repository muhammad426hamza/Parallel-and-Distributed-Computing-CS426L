import java.util.Scanner;
 
public class Q4_06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter array size: ");
        int n = input.nextInt();
        int numbers[] = new int[n];
        int result[] = new int[n];
 
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
 
        int index = 0;
        for (int i = 0; i < n; i++) {
            if (numbers[i] % 2 != 0) {
                result[index] = numbers[i];
                index++;
            }
        }
 
        for (int i = 0; i < n; i++) {
            if (numbers[i] % 2 == 0) {
                result[index] = numbers[i];
                index++;
            }
        }
 
        System.out.print("After rearranging: ");
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        input.close();
    }
}