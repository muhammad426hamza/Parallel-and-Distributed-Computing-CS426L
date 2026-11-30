import java.text.SimpleDateFormat;
import java.util.Date;
 
public class Q3_04 {
    public static void main(String[] args) {
        Date now = new Date();
        SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");
 
        System.out.println("Current system time: " + format.format(now));
    }
}