package ala.models;

import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * This class contains all game's musics.
 */
public final class SoundModel {
    //Attributes:
    private static final File MENU_MUSIC = new File(SoundModel.class.getResource("/MenuSong.wav").toExternalForm());
    private static final File NORM_HELL_MUSIC = new File("/HellNormalLevelSong.wav");
    private static final File NORM_PURGATORY_MUSIC = new File("/PurgatoryNormalLevelSong.wav");
    private static final File NORM_PARADISE_MUSIC = new File("/ParadiseNormalLevelSong.wav");
    private static final File BOSS_HELL_MUSIC = new File("/HellBossLevelSong.wav");
    private static final File BOSS_PURGATORY_MUSIC = new File("/PurgatoryBossLevelSong.wav");
    private static final File BOSS_PARADISE_MUSIC = new File("/ParadiseBossLevelSong.wav");
    private static AudioInputStream audioImput;
    private static Clip clip;
    private static boolean isOn;

   /**
     * Used only to start game's music.
     */
    public SoundModel() {
        SoundModel.setOn(true);
        try {
            SoundModel.audioImput = AudioSystem.getAudioInputStream(SoundModel.MENU_MUSIC);
            try {
                SoundModel.clip = AudioSystem.getClip();
                SoundModel.clip.open(SoundModel.audioImput);
                SoundModel.clip.loop(Clip.LOOP_CONTINUOUSLY);
            } catch (LineUnavailableException e) {
                e.printStackTrace();
            }
        } catch (UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

    //Getters&Setters:
    public static File getMenuMusic() {
        return MENU_MUSIC;
    }

    public static void setMenuMusic() {
        setMusic(MENU_MUSIC);
    }

    public static File getNormHellMusic() {
        return NORM_HELL_MUSIC;
    }

    public static void setNormalHellMusic() {
        setMusic(NORM_HELL_MUSIC);
    }

    public static File getNormPurgatoryMusic() {
        return NORM_PURGATORY_MUSIC;
    }

    public static void setNormPurgatoryMusic() {
        setMusic(NORM_PURGATORY_MUSIC);
    }

    public static File getNormParadiseMusic() {
        return NORM_PARADISE_MUSIC;
    }

    public static void setNormparadiseMusic() {
        setMusic(NORM_PARADISE_MUSIC);
    }

    public static File getBossHellMusic() {
        return BOSS_HELL_MUSIC;
    }

    public static void setBossHellMusic() {
        setMusic(BOSS_HELL_MUSIC);
    }

    public static File getBossPurgatoryMusic() {
        return BOSS_PURGATORY_MUSIC;
    }

    public static void setBossPurgatoryMusic() {
        setMusic(BOSS_PURGATORY_MUSIC);
    }

    public static File getBossParadiseMusic() {
        return BOSS_PARADISE_MUSIC;
    }

    public static void setBossParadiseMusic() {
        setMusic(BOSS_PARADISE_MUSIC);
    }

    public static boolean isOn() {
        return isOn;
    }

    public static void setOn(final boolean isOn) {
        SoundModel.isOn = isOn;
    }

    /**
     * Change the current music to the one you pass in.
     * 
     * @param music
     */
    private static void setMusic(final File music) {
        if (SoundModel.clip.isActive()) {
            SoundModel.clip.close();
            }
        if (SoundModel.isOn) {
            try {
                SoundModel.audioImput = AudioSystem.getAudioInputStream(music);
                try {
                    SoundModel.clip = AudioSystem.getClip();
                    SoundModel.clip.open(SoundModel.audioImput);

                    SoundModel.clip.loop(Clip.LOOP_CONTINUOUSLY);

                } catch (LineUnavailableException e) {
                    e.printStackTrace();
                }

            } catch (UnsupportedAudioFileException | IOException e) {
                e.printStackTrace();
            }
            }
    }

    /**
     *  Stop music.
     */
    public void setOff() {
        SoundModel.setOn(false);
        SoundModel.clip.stop();
    }

    /**
     *  Start music.
     */
    public void setOn() {
        SoundModel.setOn(true);
        SoundModel.clip.start();
    }
}
