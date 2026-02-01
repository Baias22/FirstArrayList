import java.util.ArrayList;
public class SecondFindMaximumElement {
    public static void main(String[] args) {
        ArrayList<String> movie = new ArrayList<>();
        movie.add("Titanic");
        movie.add("It");
        movie.add("Frozen");
        String theLargest = movie.get(0);
        for (int i = 0; i < movie.size(); i++) {
            if (theLargest.length() < movie.get(i).length()) {
                theLargest = movie.get(i);
            }
        }
        System.out.println("The longest string is : " + theLargest);

    }
}