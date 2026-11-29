public class Q3_20 {
    @SuppressWarnings("removal")
    public static void main(String[] args) {
        if (System.getSecurityManager() == null) {
            System.out.println("No Security Manager is established.");
        } else {
            System.out.println("A Security Manager is established.");
        }
    }
}