import java.util.ArrayList;
public class tenConvertArrayToArrayList {
    public static void main(String[] args) {
        int [] number ={1,2,3,4,5,6};
        ArrayList<Integer> conNumber = new ArrayList<>();
        for (int i = 0; i < number.length; i++) {
            conNumber.add(number[i]);
        }
        System.out.println();
        System.out.println(conNumber);
    }
    }
