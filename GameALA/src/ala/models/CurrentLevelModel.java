package ala.models;

public class CurrentLevelModel {
	
	private int currentLevel;
	
	//Constructor
	public CurrentLevelModel() {
		this.setCurrentLevel(0);
	}

	//Getter & Setter
	public int getCurrentLevel() {
		return this.currentLevel;
	}

	public void setCurrentLevel(int currentLevel) {
		this.currentLevel = currentLevel;
	}

}
