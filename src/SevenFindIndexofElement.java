import java.util.ArrayList;
public class SevenFindIndexofElement {
    public static void main(String[] args) {
        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("rose");
        flowers.add("lily");
        flowers.add("rose");
        flowers.add("Hydrangea");
        flowers.indexOf("rose");
        flowers.lastIndexOf("rose");
        System.out.println("First index of rose: " + flowers.indexOf("rose"));
        System.out.println("Last index of rose: " + flowers.lastIndexOf("rose"));

    }
    }
