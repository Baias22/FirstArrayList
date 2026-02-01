import java.util.ArrayList;
public class NinteenReplaceLetters {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("melon");
        fruits.add("pea");
        fruits.add("orange");
        fruits.add("banana");
for(int i=0; i<fruits.size();i++){
    fruits.set(i,String.valueOf(fruits.get(i).length()));
}
System.out.println("Lengths of fruits: " +fruits);

    }
}