package ala.models;

import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * SoundModel class
 * 
 */
public  class SoundModel {

	//Attributes:
	private static File menuMusic = new File("Seven Nation Army.wav");
	private static File normHellMusic = new File("we will rock you instrumental.wav");
	private static File normPurgatoryMusic = new File("Coffin Dance Astronomia Folk-Metal Cover by Alina Gingertail  Dryante.wav");
	private static File normParadiseMusic = new File("Assassins Creed III - Lindsey Stirling.wav");
	private static File bossHellMusic = new File("Tabuu - Super Smash Bros Brawl.wav");
	private static File bossPurgatoryMusic = new File("Villainous Boss Battle Theme - Dragon Ball Xenoverse 2 Extended.wav");
	private static File bossParadiselMusic = new File("The Angels Among Demons.wav");
	private static AudioInputStream audioImput;
	private static Clip clip;
	private static boolean isOn;
	
	//Constructor:
	public SoundModel() {
		SoundModel.isOn= true;
		try {
			SoundModel.audioImput = AudioSystem.getAudioInputStream(SoundModel.menuMusic);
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
	
	/**
	  * set menu music
	  * 
	  */
	public static void menuMusic() {
		if (SoundModel.clip.isActive()) {
			SoundModel.clip.close();
			}
		if (SoundModel.isOn) {
		try {
			SoundModel.audioImput = AudioSystem.getAudioInputStream(SoundModel.menuMusic);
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
	  * set hell music
	  * 
	  */
	public static void hellMusic() {
		if (SoundModel.clip.isActive()) {
			SoundModel.clip.close();
			}
		if (SoundModel.isOn) {
			try {
				SoundModel.audioImput = AudioSystem.getAudioInputStream(SoundModel.normHellMusic);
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
	  * set purgatory music
	  * 
	  */
	public static void purgatoryMusic() {
		if (SoundModel.clip.isActive()) {
			SoundModel.clip.close();
			}
		if (SoundModel.isOn) {
			try {
				SoundModel.audioImput = AudioSystem.getAudioInputStream(SoundModel.normPurgatoryMusic);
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
	  * set paradise music
	  * 
	  */
	public static void paradiseMusic() {
		if (SoundModel.clip.isActive()) {
			SoundModel.clip.close();
			}
		if (SoundModel.isOn) {
			try {
				SoundModel.audioImput = AudioSystem.getAudioInputStream(SoundModel.normParadiseMusic);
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
	  * set hell boss music
	  * 
	  */
	public static void bossHellMusic() {
		if (SoundModel.clip.isActive()) {
			SoundModel.clip.close();
			}
		if (SoundModel.isOn) {
			try {
				SoundModel.audioImput = AudioSystem.getAudioInputStream(SoundModel.bossHellMusic);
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
	  * set purgatory boss music
	  * 
	  */
	public static void bossPurgatoryMusic() {
		if (SoundModel.clip.isActive()) {
			SoundModel.clip.close();
			}
		if (SoundModel.isOn) {
			try {
				SoundModel.audioImput = AudioSystem.getAudioInputStream(SoundModel.bossPurgatoryMusic);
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
	  * set paradise boss music
	  * 
	  */
	public static void bossParadiseMusic() {
		if (SoundModel.clip.isActive()) {
			SoundModel.clip.close();
			}
		if (SoundModel.isOn) {
			try {
				SoundModel.audioImput = AudioSystem.getAudioInputStream(SoundModel.bossParadiselMusic);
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
	
	
	//Getter & Setter

	public static void setOff() {
		SoundModel.isOn = false;
		SoundModel.clip.stop();
	}

	public static void setOn() {
		SoundModel.isOn = true;
		SoundModel.clip.start();
	}
}
