import java.util.Scanner;
 
public class Q2_15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter the length of one side: ");
        double side = input.nextDouble();
 
        double area = (6 * side * side) / (4 * Math.tan(Math.PI / 6));
        System.out.println("The area of the hexagon is: " + area);

        input.close();
    }
}