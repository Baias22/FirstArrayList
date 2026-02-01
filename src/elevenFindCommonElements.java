import java.util.ArrayList;
public class elevenFindCommonElements {
    public static void main(String[] args) {
        ArrayList<String> countries = new ArrayList<>();
        countries.add("Kyrgyzstan");
        countries.add("Kazakstan");
        countries.add("America");
        countries.add("Korea");
        countries.add("Japan");
        ArrayList<String> country = new ArrayList<>();

        country.add("Korea");
        country.add("Kyrgyzstan");
        country.add("Germany");
        countries.retainAll(country);
        System.out.println("Common countries : " + countries);
    }
    }
