package ala.views;

import ala.models.BossPurgatoryLevelGeneratorModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class BossPurgatoryLevelGeneratorView extends LevelGeneratorPatternView{
	
	//Attributes:
	private Pane BOSS_LAYER = new Pane();//Layer that contains all the things related to enemy boss: life bar, attacks and himself.
	private Pane CAINO_HEALTH_LAYER = new Pane();
	
	private final static double HEALTH_BAR_X = 140;
	private final static double HEALTH_BAR_Y = 50;
	
	//private GameObjectModel gameObjectModel;SHOULD USE THIS!
	//Cerbero Model Variables:
	
	
	//Constructor:
	public BossPurgatoryLevelGeneratorView(Group sceneRoot, Scene levelScene, Stage stage, Scene menuScene, BossPurgatoryLevelGeneratorModel purgatoryGameBossLevelModel) {
		super(sceneRoot, levelScene, stage, menuScene, purgatoryGameBossLevelModel);
		
		//Set up Cerbero Model variables:
		
		//Va in cerbero this.healthBarr = new BossHealthModel(HEALTH_CERBERO_LAYER ,100, 50);
		sceneRoot.getChildren().add( BOSS_LAYER);
		sceneRoot.getChildren().add( CAINO_HEALTH_LAYER);

		
	}

	
	//Getters&Setters:
	public Pane getBOSS_LAYER() {
		return BOSS_LAYER;
	}

	public void setBOSS_LAYER(Pane bOSS_LAYER) {
		BOSS_LAYER = bOSS_LAYER;
	}


	public Pane getCAINO_HEALTH_LAYER() {
		return CAINO_HEALTH_LAYER;
	}


	public void setCAINO_HEALTH_LAYER(Pane cAINO_HEALTH_LAYER) {
		CAINO_HEALTH_LAYER = cAINO_HEALTH_LAYER;
	}


	public static double getHealthBarX() {
		return HEALTH_BAR_X;
	}


	public static double getHealthBarY() {
		return HEALTH_BAR_Y;
	}
	
}
