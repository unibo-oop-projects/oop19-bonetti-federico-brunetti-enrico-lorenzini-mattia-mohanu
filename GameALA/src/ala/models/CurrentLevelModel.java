package ala.models;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Button;

public class CurrentLevelModel {
	
	private int currentLevel;
	private List<Button> levelButtonList = new ArrayList<Button>();
	
	//Constructor
	public CurrentLevelModel(List<Button> levelButtonList) {
		this.levelButtonList = levelButtonList;
		this.setCurrentLevel(0);
		this.unlock();
	}

	//Getter & Setter
	public int getCurrentLevel() {
		return this.currentLevel;
	}

	public void setCurrentLevel(int currentLevel) {
		this.currentLevel = currentLevel;
	}

	//Unlock all buttons
	public void unlock() {
				this.levelButtonList.forEach(e->{
						if (getCurrentLevel()>=levelButtonList.indexOf(e)) {
							e.setDisable(false);
					} else {
						e.setDisable(true);
						}
					});
				}
}
