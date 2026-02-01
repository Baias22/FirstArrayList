import java.util.ArrayList;
public class nineConvertArrayList {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Bishkek");
        cities.add("Osh");
        cities.add("Zhalal-Abad");
        cities.add("London");
        cities.add("Moscow");
        String[] array = new String[cities.size()];
        for (int i = 0; i < cities.size(); i++) {
            array[i] = cities.get(i);
        }
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }
}