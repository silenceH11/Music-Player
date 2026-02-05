import javax.sound.sampled.*;
import java.io.IOException;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException{
        MusicPlayer player = new MusicPlayer();
        Volume volume = new Volume();
        Playlist playlist = new Playlist();
        Scanner sc = new Scanner(System.in);
        String response = "";

        player.loadAudio(playlist.current());
        float savedVolume = volume.loadAudioFromFile();
        player.applyVolume(savedVolume);

        System.out.println("|===== Local Spotify =====|");
        while(!response.equalsIgnoreCase("Q")){
            System.out.println("Song: " + playlist.title());
            player.getDuration();
            System.out.println("\n[P] Play\t\t\t[O] Pause\t\t\t[R] Resume");
            System.out.println("[S] Stop\t\t\t[V] Volume\t\t\t[>] Next");
            System.out.println("[<] Previous\t\t[L] ListSong\t\t[Q] Quit");
            System.out.print("Select option: ");
            response = sc.nextLine().toUpperCase();

            switch(response){
                case "P" -> player.start();
                case "O" -> player.pause();
                case "R" -> player.resume();
                case "S" -> player.stop();
                case ">" -> {
                    player.stop();
                    player.loadAudio(playlist.next());
                    player.applyVolume(savedVolume);
                    player.start();
                }
                case "<" -> {
                    player.stop();
                    player.loadAudio(playlist.previous());
                    player.applyVolume(savedVolume);
                    player.start();
                }
                case "L" -> playlist.listSong();
                case "V" -> {
                    System.out.print("Set volume (ex: -10.0/0.0): ");
                    float newVolume = sc.nextFloat();
                    sc.nextLine();
                    volume.setVolume(newVolume);
                    volume.saveAudioToFile(newVolume);
                    player.applyVolume(newVolume);
                }
                case "Q" -> player.quit();
                default -> System.out.println("Invalid Input");
            }
        }
        System.out.println("Thanks for listening!");
    }
}