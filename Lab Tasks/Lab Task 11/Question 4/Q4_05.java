import java.util.Scanner;
 
public class Q4_05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter array size: ");
        int n = input.nextInt();
        int numbers[] = new int[n];
 
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
 
        boolean ten = false;
        boolean twenty = false;
 
        for (int i = 0; i < n - 1; i++) {
            if (numbers[i] == 10 && numbers[i + 1] == 10) {
                ten = true;
            }
            if (numbers[i] == 20 && numbers[i + 1] == 20) {
                twenty = true;
            }
        }
 
        if ((ten && !twenty) || (twenty && !ten)) {
            System.out.println("True: exactly one pair is present.");
        } else {
            System.out.println("False: both pairs or no pair are present.");
        }

        input.close();
    }
}