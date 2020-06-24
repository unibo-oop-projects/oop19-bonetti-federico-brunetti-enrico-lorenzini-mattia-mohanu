package ala.models;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Button;

/**
 * CurrentLevelModel class
 * 
 */
public class CurrentLevelModel {
	
	//Attributes:
	private static int currentLevel;
	private static List<Button> levelButtonList = new ArrayList<Button>();
	
	//Constructor:
	public CurrentLevelModel(List<Button> levelButtonList) {
		CurrentLevelModel.levelButtonList = levelButtonList;
		CurrentLevelModel.forceSetCurrentLevel0();
		CurrentLevelModel.unlock();
	}
	
	//Unlock all buttons
	/**
	 * method that unlock levels
	 * 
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
	
	public static void forceSetCurrentLevel0() {
		CurrentLevelModel.currentLevel = 0;
	}

	public static void setCurrentLevel(int currentLevel) {
		if(CurrentLevelModel.getCurrentLevel()<=currentLevel) {
		CurrentLevelModel.currentLevel = currentLevel;
		}
	}

	
}
