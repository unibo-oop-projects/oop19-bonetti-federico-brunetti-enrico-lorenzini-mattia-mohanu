package ala.views;

import ala.models.LuciferBasicModel;

public interface LevelGeneratorView {
	
	/**
	 * Add layers to scene
	 * 
	 */
	public void addToScene();
	
	/**
	 * Come back to menu scene
	 * 
	 */
	public void backToMenuScene();
	
	/**
	 * Move Camera fallowing Lucifer realtime position
	 * 
	 * @param luciferBasicModel
	 * 
	 */
	public void moveCamera(LuciferBasicModel luciferBasicModel);
}
