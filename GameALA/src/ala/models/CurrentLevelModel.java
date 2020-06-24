package ala.models;

	/**
	 *	This class contains a int that indicate your current level in the game and the list of all levels in the game
	 */
public class CurrentLevelModel {
	
	//Attributes:
	private static int currentLevel;

	//Constructor
	/**
	 * Set your current level to 0 (Level 1)
	 * 
	 * @param levelButtonList
	 */
	public CurrentLevelModel() {
		CurrentLevelModel.forceSetCurrentLevel0();
		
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
