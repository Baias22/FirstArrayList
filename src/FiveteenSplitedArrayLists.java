import java.util.ArrayList;
public class FiveteenSplitedArrayLists {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        for(int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) % 2 == 0) {
                even.add(numbers.get(i));
            }
        else{
                odd.add(numbers.get(i));
            }
        }
        System.out.println("odd  numbers : " + odd);
        System.out.println("even numbers : " + even);
    }
}
