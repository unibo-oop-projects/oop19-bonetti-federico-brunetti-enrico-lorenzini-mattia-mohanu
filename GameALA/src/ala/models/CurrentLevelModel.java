package ala.models;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Button;

public class CurrentLevelModel {
	
	private static int currentLevel;
	private static List<Button> levelButtonList = new ArrayList<Button>();
	
	//Constructor
	public CurrentLevelModel(List<Button> levelButtonList) {
		CurrentLevelModel.levelButtonList = levelButtonList;
		CurrentLevelModel.setCurrentLevel(0);
		CurrentLevelModel.unlock();
	}

	//Getter & Setter
	public static int getCurrentLevel() {
		return CurrentLevelModel.currentLevel;
	}

	public static void setCurrentLevel(int currentLevel) {
		if(CurrentLevelModel.getCurrentLevel()<=currentLevel) {
		CurrentLevelModel.currentLevel = currentLevel;
		}
	}

	//Unlock all buttons
	public static void unlock() {
		CurrentLevelModel.levelButtonList.forEach(e->{
						if (getCurrentLevel()>=CurrentLevelModel.levelButtonList.indexOf(e)) {
							e.setDisable(false);
					} else {
						e.setDisable(true);
						}
					});
				}
}
