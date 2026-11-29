import java.text.SimpleDateFormat;
import java.util.Date;
 
public class Q3_05 {
    public static void main(String[] args) {
        Date now = new Date();
        SimpleDateFormat format = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS");
 
        System.out.println("Now: " + format.format(now));
    }
}
