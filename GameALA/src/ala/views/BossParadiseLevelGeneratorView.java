package ala.views;

import ala.models.BossParadiseLevelGeneratorModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class BossParadiseLevelGeneratorView extends NormalParadiseLevelGeneratorView{
	//Attributes:
	private Pane BOSS_LAYER = new Pane();//Layer that contains all the things related to enemy boss: life bar, attacks and himself.
	private Pane FIREBALL_LAYER = new Pane();
	private Pane MICHELE_HEALTH_LAYER = new Pane();
	
	private final static double HEALTH_BAR_X = 140;
	private final static double HEALTH_BAR_Y = 50;
	
	private MicheleView micheleView;
	
	private BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorView;
	
	//private BossBackgroundView bossBackgroundView; da mettere nel boss
    private ParadiseBossBackgroundView paradiseBossBackgroundView;
    
	//Constructor:
	public BossParadiseLevelGeneratorView(Group sceneRoot, Scene levelScene, Stage stage, Scene menuScene, BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorModel) {
		super(sceneRoot, levelScene, stage, menuScene, bossParadiseLevelGeneratorModel);
		
		this.micheleView = new MicheleView(BOSS_LAYER, bossParadiseLevelGeneratorModel.getMicheleModel(), new FireBallView(FIREBALL_LAYER, bossParadiseLevelGeneratorModel.getMicheleModel().getFireBallModel()), new BossHealthView(MICHELE_HEALTH_LAYER, HEALTH_BAR_X, HEALTH_BAR_Y));
		
		paradiseBossBackgroundView = new ParadiseBossBackgroundView(getBACKGROUND_LAYER(), bossParadiseLevelGeneratorModel.getBackgroundPatternModel());
    	
		sceneRoot.getChildren().add( FIREBALL_LAYER);
		sceneRoot.getChildren().add( MICHELE_HEALTH_LAYER);
		sceneRoot.getChildren().add( BOSS_LAYER);
		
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

	public static double getHealthBarX() {
		return HEALTH_BAR_X;
	}


	public static double getHealthBarY() {
		return HEALTH_BAR_Y;
	}


	public BossParadiseLevelGeneratorModel getBossParadiseLevelGeneratorView() {
		return bossParadiseLevelGeneratorView;
	}


	public void setBossParadiseLevelGeneratorView(BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorView) {
		this.bossParadiseLevelGeneratorView = bossParadiseLevelGeneratorView;
	}


	public MicheleView getMicheleView() {
		return micheleView;
	}
    
	
}
