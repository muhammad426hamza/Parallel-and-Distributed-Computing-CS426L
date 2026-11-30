import java.util.Scanner;
 
public class Q4_07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter size of first sorted array: ");
        int n1 = input.nextInt();
        int first[] = new int[n1];
 
        for (int i = 0; i < n1; i++) {
            System.out.print("Enter first array value " + (i + 1) + ": ");
            first[i] = input.nextInt();
        }
 
        System.out.print("Enter size of second sorted array: ");
        int n2 = input.nextInt();
        int second[] = new int[n2];
 
        for (int i = 0; i < n2; i++) {
            System.out.print("Enter second array value " + (i + 1) + ": ");
            second[i] = input.nextInt();
        }
 
        int result[] = new int[n1 + n2];
        int i = 0, j = 0, k = 0;
 
        while (i < n1 && j < n2) {
            if (first[i] < second[j]) {
                result[k] = first[i];
                i++;
            } else {
                result[k] = second[j];
                j++;
            }
            k++;
        }
 
        while (i < n1) {
            result[k] = first[i];
            i++;
            k++;
        }
 
        while (j < n2) {
            result[k] = second[j];
            j++;
            k++;
        }
 
        System.out.print("Merged sorted array: ");
        for (int x = 0; x < result.length; x++) {
            System.out.print(result[x] + " ");
        }

        input.close();
    }
}