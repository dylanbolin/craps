/*
 * TCSS 305 - Craps Game
 * Fall 2026
 */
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

/**
 * SoundPlayer loads and plays the game's sound effects. It is a static
 * utility class and cannot be instantiated.
 *
 * @author Dylan Bolin
 * @version 16 December 2026
 */
public final class SoundPlayer {

    /** The loaded clips, keyed by sound. Sounds that failed to load are absent. */
    private static final Map<Sound, Clip> CLIPS = new EnumMap<>(Sound.class);

    /** Whether sound playback is currently muted. */
    private static boolean muted = false;

    /** Prevents instantiation of this utility class. */
    private SoundPlayer() { }

    /**
     * Loads every sound effect into memory. A sound that cannot be found or
     * loaded is reported on standard error and skipped.
     */
    public static void preload() {
        for (final Sound sound : Sound.values()) {
            try (InputStream raw = SoundPlayer.class.getResourceAsStream(sound.myPath)) {
                if (raw == null) {
                    System.err.println("Sound not found: " + sound.myPath);
                    continue;
                }
                final AudioInputStream audio =
                    AudioSystem.getAudioInputStream(new BufferedInputStream(raw));
                final Clip clip = AudioSystem.getClip();
                clip.open(audio);
                CLIPS.put(sound, clip);
            } catch (UnsupportedAudioFileException | IOException
                     | LineUnavailableException e) {
                System.err.println("Could not load " + sound.myPath + ": " + e.getMessage());
            }
        }
    }

    /**
     * Plays the given sound from the beginning, restarting it if it is already
     * playing. Does nothing if sound is muted or the sound failed to load.
     *
     * @param theSound the sound to play
     */
    public static void play(final Sound theSound) {
        if (muted) {
            return;
        }
        final Clip clip = CLIPS.get(theSound);
        if (clip == null) {
            return;
        }
        if (clip.isRunning()) {
            clip.stop();
        }
        clip.setFramePosition(0);
        clip.start();
    }

    /**
     * Mutes or unmutes sound playback.
     *
     * @param theMuted true to mute; false to unmute
     */
    public static void setMuted(final boolean theMuted) {
        muted = theMuted;
    }

    /**
     * The sound effects available in the game, each tied to a resource path.
     */
    public enum Sound {
        /** Played after a roll that does not end the round. */
        ROLL("/sounds/roll.wav"),

        /** Played when the player wins a round. */
        WIN("/sounds/win.wav"),

        /** Played when the player loses a round. */
        LOSE("/sounds/lose.wav"),

        /** Played when the player goes bankrupt. */
        BANKRUPT("/sounds/bankrupt.wav");

        /** The classpath location of the sound file. */
        private final String myPath;

        /**
         * Constructs a sound with the given resource path.
         *
         * @param thePath the classpath location of the sound file
         */
        Sound(final String thePath) {
            myPath = thePath;
        }
    }

}