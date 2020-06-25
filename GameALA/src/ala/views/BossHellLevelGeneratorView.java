package ala.views;

import ala.models.BossHellLevelGeneratorModel;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * BossHellLevelGeneratorView class
 * 
 */
public class BossHellLevelGeneratorView extends NormalHellLevelGeneratorView{
	//Attributes:
	private final static double HEALTH_BAR_WIDTH = 140;//these are parameters of the life's rectangle
	private final static double HEALTH_BAR_HEIGHT = 50;
	
	private BossHellLevelGeneratorModel bossHellLevelGeneratorModel;
	
	private Pane BOSS_LAYER = new Pane();//Layer that contains all the things related to enemy boss: life bar, attacks and himself.
	private Pane FIREBALL_CERBERO_LAYER = new Pane();//SHOULD USE A SINGLE LAYER
	private Pane FIRERAIN_CERBERO_LAYER = new Pane();
	private Pane HEALTH_CERBERO_LAYER = new Pane();
	
	HellBossBackgroundView hellBossBackgroundView;
	
	//Cerbero Model Variables:
	private CerberoView cerberoView;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param sceneRoot
	  * @param levelScene
	  * @param stage
	  * @param menuScene
	  * @param bossHellLevelGeneratorModel
	  * 
	  */
	public BossHellLevelGeneratorView(Pane sceneRoot, Scene levelScene, Stage stage, Scene menuScene, BossHellLevelGeneratorModel bossHellLevelGeneratorModel) {
		super(sceneRoot, levelScene, stage, menuScene, bossHellLevelGeneratorModel);
		
		this.hellBossBackgroundView = new HellBossBackgroundView(getBACKGROUND_LAYER(), bossHellLevelGeneratorModel.getBackgroundPatternModel());
		
		//Set up Cerbero Model variables:
		this.bossHellLevelGeneratorModel = bossHellLevelGeneratorModel;
		//Va in cerbero this.healthBarr = new BossHealthModel(HEALTH_CERBERO_LAYER ,100, 50);
		sceneRoot.getChildren().add( BOSS_LAYER);
		sceneRoot.getChildren().add( FIRERAIN_CERBERO_LAYER);
		sceneRoot.getChildren().add( FIREBALL_CERBERO_LAYER);
		sceneRoot.getChildren().add( HEALTH_CERBERO_LAYER);
		
		Thread father = Thread.currentThread();
		this.cerberoView = new CerberoView(BOSS_LAYER, this.bossHellLevelGeneratorModel.getCerberoModel(), new FireBallView(FIREBALL_CERBERO_LAYER, this.bossHellLevelGeneratorModel.getCerberoModel().getFireBallModel()), new FireRainView(FIRERAIN_CERBERO_LAYER, this.bossHellLevelGeneratorModel.getCerberoModel().getFireRainModel()), new BossHealthView(HEALTH_CERBERO_LAYER, HEALTH_BAR_WIDTH, HEALTH_BAR_HEIGHT), father);
	}

	
	//Getters&Setters:
	public Pane getBOSS_LAYER() {
		return BOSS_LAYER;
	}

	public void setBOSS_LAYER(Pane bOSS_LAYER) {
		BOSS_LAYER = bOSS_LAYER;
	}

	public Pane getFIREBALL_CERBERO_LAYER() {
		return FIREBALL_CERBERO_LAYER;
	}

	public void setFIREBALL_CERBERO_LAYER(Pane fIREBALL_CERBERO_LAYER) {
		FIREBALL_CERBERO_LAYER = fIREBALL_CERBERO_LAYER;
	}

	public Pane getFIRERAIN_CERBERO_LAYER() {
		return FIRERAIN_CERBERO_LAYER;
	}

	public void setFIRERAIN_CERBERO_LAYER(Pane fIRERAIN_CERBERO_LAYER) {
		FIRERAIN_CERBERO_LAYER = fIRERAIN_CERBERO_LAYER;
	}

	public Pane getHEALTH_CERBERO_LAYER() {
		return HEALTH_CERBERO_LAYER;
	}

	public void setHEALTH_CERBERO_LAYER(Pane hEALTH_CERBERO_LAYER) {
		HEALTH_CERBERO_LAYER = hEALTH_CERBERO_LAYER;
	}
	public CerberoView getCerberoView() {
		return cerberoView;
	}

	public void setCerberoView(CerberoView cerberoView) {
		this.cerberoView = cerberoView;
	}

	public BossHellLevelGeneratorModel getBossHellLevelGeneratorModel() {
		return bossHellLevelGeneratorModel;
	}

	public void setBossHellLevelGeneratorModel(BossHellLevelGeneratorModel bossHellLevelGeneratorModel) {
		this.bossHellLevelGeneratorModel = bossHellLevelGeneratorModel;
	}
}
