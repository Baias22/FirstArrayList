import java.util.ArrayList;
import java.util.Collections;
public class SixteenDaysOfWeek {
    public static void main(String[] args) {
        ArrayList<String> week = new ArrayList<>();
        week.add("Monday");
        week.add("Tuesday");
        week.add("Wednesday");
        week.add("Thursday");
        week.add("Friday");
        week.add("Saturday");
        week.add("Sunday");
System.out.println("first array : "+week);
Collections.rotate(week,2);
System.out.println("rotated list : " + week);
    }
}
