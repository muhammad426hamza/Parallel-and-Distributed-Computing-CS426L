import java.math.BigInteger;
 
public class Q3_15 {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
 
        for (int i = 2; i <= number / 2; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
 
    public static void showResult(String name, int type) {
        long sum = 0;
        BigInteger product = BigInteger.ONE;
        int count = 0;
        int number = 0;
 
        while (count < 100) {
            if (type == 0) {
                number = count + 1;       // Natural: 1 to 100
            } else if (type == 1) {
                number = (count + 1) * 2; // Even: 2 to 200
            } else if (type == 2) {
                number = count * 2 + 1;   // Odd: 1 to 199
            } else if (type == 3) {
                number = count;           // Whole: 0 to 99
            } else {
                number++;
                if (!isPrime(number)) {
                    continue;
                }
            }
 
            sum = sum + number;
            product = product.multiply(BigInteger.valueOf(number));
            count++;
        }
 
        System.out.println("\n" + name + " numbers:");
        System.out.println("Sum = " + sum);
        System.out.println("Product = " + product);
    }
 
    public static void main(String[] args) {
        showResult("First 100 natural", 0);
        showResult("First 100 even", 1);
        showResult("First 100 odd", 2);
        showResult("First 100 whole", 3);
        showResult("First 100 prime", 4);
    }
}