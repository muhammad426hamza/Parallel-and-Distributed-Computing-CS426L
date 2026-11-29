public class Q2_12 {
    public static void main(String[] args) {
        String version = System.getProperty("java.version");
        String home = System.getProperty("java.home");
 
        System.out.println("Java is installed.");
        System.out.println("Java version = " + version);
        System.out.println("Java location = " + home);
        System.out.println("To update Java, install JDK 27 and set JAVA_HOME and PATH.");
    }
}