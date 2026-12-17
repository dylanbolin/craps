package view;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.EnumMap;
import java.util.Map;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public final class SoundPlayer {

    public enum Sound {
        ROLL("/sounds/roll.wav"),
        WIN("/sounds/win.wav"),
        LOSE("/sounds/lose.wav"),
        BANKRUPT("/sounds/bankrupt.wav");

        private final String path;

        Sound(final String thePath) {
            path = thePath;
        }
    }

    private static final Map<Sound, Clip> CLIPS = new EnumMap<>(Sound.class);
    private static boolean muted = false;

    private SoundPlayer() { }

    public static void preload() {
        for (Sound sound : Sound.values()) {
            try (InputStream raw = SoundPlayer.class.getResourceAsStream(sound.path)) {
                if (raw == null) {
                    System.err.println("Sound not found: " + sound.path);
                    continue;
                }
                AudioInputStream audio =
                    AudioSystem.getAudioInputStream(new BufferedInputStream(raw));
                Clip clip = AudioSystem.getClip();
                clip.open(audio);
                CLIPS.put(sound, clip);
            } catch (UnsupportedAudioFileException | IOException
                     | LineUnavailableException e) {
                System.err.println("Could not load " + sound.path + ": " + e.getMessage());
            }
        }
    }

    public static void play(final Sound theSound) {
        if (muted) {
            return;
        }
        Clip clip = CLIPS.get(theSound);
        if (clip == null) {
            return;
        }
        if (clip.isRunning()) {
            clip.stop();
        }
        clip.setFramePosition(0);
        clip.start();
    }

    public static void setMuted(final boolean theMuted) {
        muted = theMuted;
    }

}