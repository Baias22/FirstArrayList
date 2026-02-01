import java.util.ArrayList;
public class firstMergeUniqueElements {
    public static void main(String[] args) {
        ArrayList<String> books = new ArrayList<>();
        books.add("Meken");
        books.add("ala-too");

        ArrayList<String> books1 = new ArrayList<>();
        books1.add("Bishkek");
        books1.add("My family");
        books1.add("Meken");

        ArrayList<String> mergedList = new ArrayList<>();
        mergedList.addAll(books1);
        mergedList.addAll(books);

        System.out.println("Merged Array : " + mergedList);
        for (int i = 0; i < mergedList.size(); i++) {
            if (mergedList.indexOf(mergedList.get(i)) != i) {
                mergedList.remove(i);
                i--;
            }
        }
        System.out.println("Array without duplicates : " + mergedList);
    }
}