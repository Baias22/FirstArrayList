import java.util.ArrayList;
public class ThirdCountOccurrences {
    public static void main(String[] args) {
        ArrayList<String> foods = new ArrayList<>();
        foods.add("pizza");
        foods.add("Sandwitch");
        foods.add("pizza");
        foods.add("ice-cream");
        foods.add("pizza");
        int amount = 0;
        for (int i = 0; i < foods.size(); i++) {
            if (foods.get(i).equalsIgnoreCase("pizza")) {
                amount++;
            }
        }
        System.out.println("The word pizza repeats : " + amount + " times");
    }
}
