import java.util.Scanner;
 
public class Q2_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter number of sides: ");
        int n = input.nextInt();
 
        System.out.print("Enter length of each side: ");
        double side = input.nextDouble();
 
        if (n >= 3) {
            double area = (n * side * side) / (4 * Math.tan(Math.PI / n));
            System.out.println("Area of polygon = " + area);
        } else {
            System.out.println("A polygon must have at least 3 sides.");
        }

        input.close();
    }
}