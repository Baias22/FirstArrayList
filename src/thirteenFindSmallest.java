import java.util.ArrayList;
public class thirteenFindSmallest {
    public static void main(String[] args) {
        ArrayList<String> songs = new ArrayList<>();
        songs.add(" Maria");
        songs.add("Still with you");
        songs.add("Next to you");
        songs.add("In memoriam");
        songs.add("Storm");
        String theShortest = songs.get(0);
        for (int i = 0; i< songs.size(); i++){
            if((songs.get(i)).length()<theShortest.length() ){
                theShortest=songs.get(i);
            }
        }
        System.out.println("The shortest song is: "+theShortest);
    }
}