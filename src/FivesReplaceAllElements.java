import java.util.ArrayList;
public class FivesReplaceAllElements {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("green");
        colors.add("white");
        colors.add("black");
        colors.add("pink");
        colors.add("orange");
        for (int i = 0; i < colors.size(); i++) {
            colors.set(i, "black");
        }
        System.out.println("Array replaced by color black : " + colors);
    }
    }
