package ala.models;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Button;

/**
<<<<<<< HEAD
 * CurrentLevelModel class
 * 
=======
 *	This class contains a int that indicate your current level in the game and the list of all levels in the game
>>>>>>> 3cf0c5ae29520c606a53df351bb5c62788452f15
 */
public class CurrentLevelModel {
	
	//Attributes:
	private static int currentLevel;
	private static List<Button> levelButtonList = new ArrayList<Button>();
	

	//Constructor
	/**
	 * Set your current level to 0 (Level 1)
	 * 
	 * @param levelButtonList
	 */
	public CurrentLevelModel(List<Button> levelButtonList) {
		CurrentLevelModel.levelButtonList = levelButtonList;
		CurrentLevelModel.forceSetCurrentLevel0();
		CurrentLevelModel.unlock();
	}
	
		/**
		 * Unlock the levels based on your current game progression
		 */
		public static void unlock() {
			CurrentLevelModel.levelButtonList.forEach(e->{
							if (getCurrentLevel()>=CurrentLevelModel.levelButtonList.indexOf(e)) {
								e.setDisable(false);
						} else {
							e.setDisable(true);
							}
						});
					}

	//Getter & Setter
	public static int getCurrentLevel() {
		return CurrentLevelModel.currentLevel;
	}
	
	/**
	 * Set your level to 0
	 */
	public static void forceSetCurrentLevel0() {
		CurrentLevelModel.currentLevel = 0;
	}

	/**
	 * Update your level only if it higher than your current level
	 * 
	 * @param updateLevel
	 */
	public static void setCurrentLevel(int updateLevel) {
		if(CurrentLevelModel.getCurrentLevel()<=updateLevel) {
		CurrentLevelModel.currentLevel = updateLevel;
		}
	}

	
}
