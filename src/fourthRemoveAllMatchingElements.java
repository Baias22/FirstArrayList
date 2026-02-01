import java.util.ArrayList;
public class fourthRemoveAllMatchingElements {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("banana");
        fruits.add("grapes");
        fruits.add("banana");
        fruits.add("tangerine");
        fruits.add("apple");
        fruits.removeIf(fruit -> fruit.equalsIgnoreCase("banana"));
        System.out.println("Array without word banana : " + fruits);
    }
}