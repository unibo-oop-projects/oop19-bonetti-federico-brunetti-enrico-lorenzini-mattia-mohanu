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
 */
public class SaveGameModel {
	
		//file where to save current game
		private static File file;
		
		//Constructor:
		public SaveGameModel() {
			file=new File("saved_game");
		}
		//----------------------------------------------
		
		/**
		  * Save game method
		  * 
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
			  * Load game method
			  * 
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
