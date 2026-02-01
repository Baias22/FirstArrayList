import java.util.ArrayList;
public class Twenty {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> grandfather = new ArrayList<>();

        ArrayList<String> grandFirstSon = new ArrayList<>();
        grandFirstSon.add("Baias");
        grandFirstSon.add("Kanym");
        ArrayList<String> grandSecondSon = new ArrayList<>();
        grandSecondSon.add("Aruuke");
        grandSecondSon.add("Zhazulan");
        ArrayList<String> grandThirdSon = new ArrayList<>();
        grandThirdSon.add("Saikal");
        grandThirdSon.add("Myskal");

        grandfather.add(grandFirstSon);
        grandfather.add(grandSecondSon);
        grandfather.add(grandThirdSon);
        System.out.println(grandfather);
    }
}
