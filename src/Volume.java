import javax.sound.sampled.*;
import java.io.PrintWriter;
import java.util.Scanner;
import java.io.File;

public class Volume {
    private final String filePath = "resources/sound/volume.txt";
    private float volume = 0.0f;

    public float loadAudioFromFile() {
        try(Scanner sc = new Scanner(new File(filePath))){
            volume = sc.nextFloat();
        } catch (Exception e) {
            volume = 0.0f;
        }
        return volume;
    }

    public void saveAudioToFile(float volume) {
        try(PrintWriter writer = new PrintWriter(filePath)){
            writer.println(volume);
        } catch (Exception e) {
            System.err.println("Something went wrong!");
        }
    }

    public float getVolume(){
        return volume;
    }

    public void setVolume(float volume){
        if(volume < -80.0f || volume > 6.0f){
            System.err.println("Volume out of range");
        } else{
            this.volume = volume;
        }
    }
}
