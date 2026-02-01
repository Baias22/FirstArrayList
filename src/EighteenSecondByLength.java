import java.util.ArrayList;
public class EighteenSecondByLength {
    public static void main(String[] args) {
        ArrayList<String> movie = new ArrayList<>();
        movie.add("King of the Earth");
        movie.add("Start-up 2020");
        movie.add("legend of the ocean");
        movie.add("Emily in Paris");
        String longest = movie.get(0);
        for (int i = 1; i < movie.size(); i++) {
            if (movie.get(i).length() > longest.length()) {
                longest = movie.get(i);
            }
        }
        movie.remove(longest);
        String secondLongest = movie.get(0);
        for (int i = 1; i < movie.size(); i++) {
            if (movie.get(i).length() > secondLongest.length()) {
                secondLongest = movie.get(i);
            }
        }
        System.out.println("Second longest: " + secondLongest);
    }
}