import java.util.ArrayList;
public class SeventeenRemoneNull {
    public static void main(String[] args) {
        ArrayList<String> name  = new ArrayList<>();
        name.add("Baias");
        name.add("V");
        name.add(null);
        name.add(null);
        name.add("Kamila Valieva");
        name.add(null);
        name.removeIf(n->n==null);
        System.out.println(name);
    }
}
