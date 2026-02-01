import java.util.ArrayList;
public class SixCheckSublistPresence {
    public static void main(String[] args) {
        ArrayList<String> sports = new ArrayList<>();
        sports.add("chess");
        sports.add("ice skating");
        sports.add("football");
        sports.add("tennis");
        ArrayList<String> sports1 = new ArrayList<>();
        sports1.add("ice skating");
        sports1.add("chess");
        if (sports.containsAll(sports1)) {
            System.out.println("yes, it is  ");
        } else {
            System.out.println("no ");
        }
    }
}