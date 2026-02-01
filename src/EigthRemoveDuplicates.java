import java.util.ArrayList;
public class EigthRemoveDuplicates {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();
        animals.add("cat");
        animals.add("dog");
        animals.add("zebra");
        animals.add("dog");
        animals.add("cat");
        for (int i = 0; i < animals.size(); i++) {
            if (animals.indexOf(animals.get(i)) != i) {
                int index = (animals.indexOf(animals.get(i)));
                animals.remove(index);
                i--;
            }
        }
        System.out.println(animals);
    }
    }
