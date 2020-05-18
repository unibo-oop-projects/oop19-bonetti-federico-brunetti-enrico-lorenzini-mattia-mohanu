package ala.views;

import ala.models.ParadiseGameBossLevelModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class ParadiseGameBossLevelView extends GameLevelView{
	//Attributes:
	private Pane BOSS_LAYER = new Pane();//Layer that contains all the things related to enemy boss: life bar, attacks and himself.
	private Pane MICHELE_HEALTH_LAYER = new Pane();
	
	private final static double HEALTH_BAR_X = 140;
	private final static double HEALTH_BAR_Y = 50;
	
	//Constructor:
	public ParadiseGameBossLevelView(Group sceneRoot, Scene levelScene, Stage stage, Scene menuScene, ParadiseGameBossLevelModel paradiseGameBossLevelModel) {
		super(sceneRoot, levelScene, stage, menuScene, paradiseGameBossLevelModel);
		
		//Set up Cerbero Model variables:
		
		//Va in cerbero this.healthBarr = new BossHealthModel(HEALTH_CERBERO_LAYER ,100, 50);
		sceneRoot.getChildren().add( BOSS_LAYER);
		sceneRoot.getChildren().add( MICHELE_HEALTH_LAYER);

		
	}

	
	//Getters&Setters:
	public Pane getBOSS_LAYER() {
		return BOSS_LAYER;
	}

	public void setBOSS_LAYER(Pane bOSS_LAYER) {
		BOSS_LAYER = bOSS_LAYER;
	}


	public Pane getMICHELE_HEALTH_LAYER() {
		return MICHELE_HEALTH_LAYER;
	}


	public void setMICHELE_HEALTH_LAYER(Pane mICHELE_HEALTH_LAYER) {
		MICHELE_HEALTH_LAYER = mICHELE_HEALTH_LAYER;
	}


	public static double getHealthBarX() {
		return HEALTH_BAR_X;
	}


	public static double getHealthBarY() {
		return HEALTH_BAR_Y;
	}
    
	
}
