package ala.views;

import ala.models.BossParadiseLevelGeneratorModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class BossParadiseLevelGeneratorView extends NormalParadiseLevelGeneratorView{
	//Attributes:
	private final static double HEALTH_BAR_WIDTH = 140;//DEVONO STARENEL MODEL
	private final static double HEALTH_BAR_HEIGHT = 50;
	
	private Pane BOSS_LAYER = new Pane();//Layer that contains all the things related to enemy boss: life bar, attacks and himself.
	private Pane FIREBALL_LAYER = new Pane();
	private Pane MICHELE_HEALTH_LAYER = new Pane();
	
	private MicheleView micheleView;
	
	private BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorModel;
	
	//private BossBackgroundView bossBackgroundView; da mettere nel boss
    private ParadiseBossBackgroundView paradiseBossBackgroundView;
    
	//Constructor:
	public BossParadiseLevelGeneratorView(Group sceneRoot, Scene levelScene, Stage stage, Scene menuScene, BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorModel) {
		super(sceneRoot, levelScene, stage, menuScene, bossParadiseLevelGeneratorModel);
		
		paradiseBossBackgroundView = new ParadiseBossBackgroundView(getBACKGROUND_LAYER(), bossParadiseLevelGeneratorModel.getBackgroundPatternModel());
    	
		sceneRoot.getChildren().add( FIREBALL_LAYER);
		sceneRoot.getChildren().add( MICHELE_HEALTH_LAYER);
		sceneRoot.getChildren().add( BOSS_LAYER);
		
		this.micheleView = new MicheleView(BOSS_LAYER, this.bossParadiseLevelGeneratorModel.getMicheleModel(), new FireBallView(FIREBALL_LAYER, this.bossParadiseLevelGeneratorModel.getMicheleModel().getFireBallModel()), new BossHealthView(MICHELE_HEALTH_LAYER, HEALTH_BAR_WIDTH, HEALTH_BAR_HEIGHT));
	}

	
	//Getters&Setters:
	public Pane getBOSS_LAYER() {
		return BOSS_LAYER;
	}

	public ParadiseBossBackgroundView getParadiseBossBackgroundView() {
		return paradiseBossBackgroundView;
	}


	public void setParadiseBossBackgroundView(ParadiseBossBackgroundView paradiseBossBackgroundView) {
		this.paradiseBossBackgroundView = paradiseBossBackgroundView;
	}


	public void setMicheleView(MicheleView micheleView) {
		this.micheleView = micheleView;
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

	public MicheleView getMicheleView() {
		return micheleView;
	}


	public Pane getFIREBALL_LAYER() {
		return FIREBALL_LAYER;
	}


	public BossParadiseLevelGeneratorModel getBossParadiseLevelGeneratorModel() {
		return bossParadiseLevelGeneratorModel;
	}
}
