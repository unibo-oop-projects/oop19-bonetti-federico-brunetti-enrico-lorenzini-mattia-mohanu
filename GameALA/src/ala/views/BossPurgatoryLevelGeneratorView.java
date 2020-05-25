package ala.views;


import ala.models.BossPurgatoryLevelGeneratorModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class BossPurgatoryLevelGeneratorView extends NormalPurgatoryLevelGeneratorView {
	
	//Attributes:
	private Pane BOSS_LAYER = new Pane();//Layer that contains all the things related to enemy boss: life bar, attacks and himself.
	private Pane CAINO_HEALTH_LAYER = new Pane();
	private Pane MOON_LAYER = new Pane();
	private Pane FIREBALL_LAYER = new Pane();
	
	private final static double HEALTH_BAR_X = 140;
	private final static double HEALTH_BAR_Y = 50;
	
	private CainoView cainoView;
	
	private BossPurgatoryLevelGeneratorModel bossPurgatoryLevelGeneratorModel;
	//Cerbero Model Variables:
    private PurgatoryBossBackgroundView purgatoryBossBackgroundView;
    
	//Constructor:
	public BossPurgatoryLevelGeneratorView(Group sceneRoot, Scene levelScene, Stage stage, Scene menuScene, BossPurgatoryLevelGeneratorModel bossPurgatoryLevelGeneratorModel) {
		//Va in cerbero this.healthBarr = new BossHealthModel(HEALTH_CERBERO_LAYER ,100, 50);
		super(sceneRoot, levelScene, stage, menuScene, bossPurgatoryLevelGeneratorModel);

		this.bossPurgatoryLevelGeneratorModel = bossPurgatoryLevelGeneratorModel;
		this.cainoView = new CainoView(BOSS_LAYER, bossPurgatoryLevelGeneratorModel.getCainoModel(), bossPurgatoryLevelGeneratorModel.getLuciferModel(), new MoonView(MOON_LAYER, bossPurgatoryLevelGeneratorModel.getCainoModel().getMoonModel()),new FireBallView(FIREBALL_LAYER, bossPurgatoryLevelGeneratorModel.getCainoModel().getFireBallModel()), new BossHealthView(CAINO_HEALTH_LAYER, HEALTH_BAR_X, HEALTH_BAR_Y));

		purgatoryBossBackgroundView = new PurgatoryBossBackgroundView(getBACKGROUND_LAYER(), this.bossPurgatoryLevelGeneratorModel.getBackgroundPatternModel());

		sceneRoot.getChildren().add( MOON_LAYER);
		sceneRoot.getChildren().add( BOSS_LAYER);
		sceneRoot.getChildren().add( CAINO_HEALTH_LAYER);
		sceneRoot.getChildren().add( FIREBALL_LAYER);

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


	public Pane getFIREBALL_LAYER() {
		return FIREBALL_LAYER;
	}


	public void setFIREBALL_LAYER(Pane fIREBALL_LAYER) {
		FIREBALL_LAYER = fIREBALL_LAYER;
	}


	public static double getHealthBarX() {
		return HEALTH_BAR_X;
	}


	public static double getHealthBarY() {
		return HEALTH_BAR_Y;
	}

	public CainoView getCainoView() {
		return cainoView;
	}

	public BossPurgatoryLevelGeneratorModel getBossPurgatoryLevelGeneratorModel() {
		return bossPurgatoryLevelGeneratorModel;
	}

	public PurgatoryBossBackgroundView getPurgatoryBossBackgroundView() {
		return purgatoryBossBackgroundView;
	}
}
