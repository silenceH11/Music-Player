import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;
import java.time.Duration;

public class MusicPlayer{
    private Clip clip;
    private long pause;

    public void loadAudio(String filePath) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        File file = new File(filePath);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        clip = AudioSystem.getClip();
        clip.open(audioStream);
    }

    public void start(){
        clip.start();
    }

    public void stop(){
        clip.stop();
    }

    public void pause(){
        pause = clip.getMicrosecondPosition();
        clip.stop();
    }

    public void resume(){
        clip.setMicrosecondPosition(pause);
        clip.start();
    }

    public void quit(){ clip.close(); }

    public void getDuration(){
        long microsecond = clip.getMicrosecondLength();
        Duration duration = Duration.ofNanos(microsecond * 1000);
        int minutes = duration.toMinutesPart();
        int seconds = duration.toSecondsPart();
        System.out.printf("Duration: %02d:%02d", minutes, seconds);
    }

    public void applyVolume(float newVolume) {
        if (clip != null && clip.isControlSupported(FloatControl.Type.MASTER_GAIN)){
            FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            control.setValue(newVolume);
        }
    }
}