import java.util.ArrayList;
public class twelveRemoveEven {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        name.add(" missAzhar");
        name.add("Baias");
        name.add("Aidana");
        name.add("Kanym");
        name.add("Kamila");
        for (int i = 0; i < name.size(); i++) {
            if (name.get(i).length() % 2 == 0) {
                name.remove(i);
                i--;
            }
        }
        System.out.println(name);
    }
    }
