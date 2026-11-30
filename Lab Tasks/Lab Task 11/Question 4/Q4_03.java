public class Q4_03 {
    public static void main(String[] args) {
        long start = System.nanoTime();
 
        long sum = 0;
        for (int i = 1; i <= 100000; i++) {
            sum = sum + i;
        }
 
        long end = System.nanoTime();
        long time = end - start;
 
        System.out.println("Sum = " + sum);
        System.out.println("Execution time = " + time + " nanoseconds");
    }
}