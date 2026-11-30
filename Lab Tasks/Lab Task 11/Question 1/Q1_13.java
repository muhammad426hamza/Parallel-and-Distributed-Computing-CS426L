import java.util.Scanner;
 
public class Q1_13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter height: ");
        double height = input.nextDouble();
 
        System.out.print("Enter width: ");
        double width = input.nextDouble();
 
        double area = height * width;
        double perimeter = 2 * (height + width);
 
        System.out.println("\nArea = " + area);
        System.out.println("Perimeter = " + perimeter);

        input.close();
    }
}