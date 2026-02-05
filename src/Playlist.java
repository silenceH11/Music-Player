import java.util.ArrayList;
public class Playlist {
    private ArrayList<String> songs = new ArrayList<>();
    private int index = 0;

    Playlist(){
        songs.add("resources/music/");
        songs.add("resources/music/");
        songs.add("resources/music/");
        songs.add("resources/music/");
        songs.add("resources/music/");
    }

    public String current(){
        return songs.get(index);
    }

    public String next(){
        index = (index + 1) % songs.size();
        return current();
    }

    public String previous(){
        index = (index - 1 + songs.size()) % songs.size();
        return current();
    }

    public void listSong(){
        for (String song: songs){
            System.out.println("[*] " + song.substring((song.lastIndexOf("/")+1), song.indexOf(".wav")));
        }
    }

    public String title(){
        String title = current();
        return title.substring((title.lastIndexOf("/")+1), title.indexOf(".wav"));
    }
}