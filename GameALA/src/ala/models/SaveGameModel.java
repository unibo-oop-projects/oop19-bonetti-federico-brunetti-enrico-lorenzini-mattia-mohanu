package ala.models;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * SaveGamemodel class
 * 
 *	This class takes care of saving and loading data 
 *	It save and load a int that indicate the level you have unlocked in the game
 */
public class SaveGameModel {
	
		//file where to save current game
		private static File file;
		
		//Constructor
		/**
		 * Create the file saved_game in the game folder where to save your progress
		 */
		public SaveGameModel() {
			file=new File("saved_game");
		}
		//----------------------------------------------
		
			//Save game method
			/**
			 * Save your progress in the file saved_game
			 */
			public static  void saveGame() {
				try {
					BufferedWriter bw = new BufferedWriter(new FileWriter(file));
					bw.write(CurrentLevelModel.getCurrentLevel());
					bw.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			/**
			 * Load your progress from file saved_game, if there is no file it will set your progress to 0 (level 1) and throw FileNotFoundException
			 * 
			 * @throws FileNotFoundException
			 */
			public static void loadGame() throws FileNotFoundException{
				int i=0;
				BufferedReader br;
				try {
					br = new BufferedReader(new FileReader(file));
					i=br.read();
				} catch (IOException e) {
					e.printStackTrace();
				}
				CurrentLevelModel.setCurrentLevel(i);
			}
		//----------------------------------------------
}
