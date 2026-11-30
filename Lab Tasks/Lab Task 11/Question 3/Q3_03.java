import java.io.File;
import java.util.Scanner;
 
public class Q3_03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter the full file path: ");
        String path = input.nextLine();
 
        File file = new File(path);
 
        if (file.exists() && file.isFile()) {
            System.out.println("File size = " + file.length() + " bytes");
        } else {
            System.out.println("File does not exist.");
        }

        input.close();
    }
}