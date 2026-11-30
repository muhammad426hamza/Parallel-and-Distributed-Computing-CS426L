import java.util.Map;
import java.util.Properties;
 
public class Q4_01 {
    public static void main(String[] args) {
        System.out.println("SYSTEM ENVIRONMENT:");
        Map<String, String> environment = System.getenv();
 
        for (String key : environment.keySet()) {
            System.out.println(key + " = " + environment.get(key));
        }
 
        System.out.println("\nSYSTEM PROPERTIES:");
        Properties properties = System.getProperties();
        properties.list(System.out);
    }
}