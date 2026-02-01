import java.util.ArrayList;
public class fourteenReplace {
    public static void main(String[] args) {
        ArrayList<String> songs1 = new ArrayList<>();
        songs1.add(" Maria");
        songs1.add("Still with you");
        songs1.add("Next to you");
        songs1.add("In memoriam");
        songs1.add("Storm");
        for (int i = 0; i < songs1.size(); i++) {
            String word = songs1.get(i);
            String newWord = "";

            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);

                if (ch == 'A' || ch == 'a' || ch == 'E' || ch == 'e' || ch == 'I' || ch == 'i' || ch == 'O' || ch == 'o' || ch == 'U' || ch == 'u') {
                    newWord += '*';
                } else {
                    newWord += ch;
                }
            }
            songs1.set(i, newWord);
        }
        System.out.println(songs1);
    }
}