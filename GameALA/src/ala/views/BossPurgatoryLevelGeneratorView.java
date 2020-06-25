package ala.views;


import ala.models.BossPurgatoryLevelGeneratorModel;
import ala.models.LuciferModel;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * BossPurgatoryLevelGeneratorView class
 * 
 */
public class BossPurgatoryLevelGeneratorView extends NormalPurgatoryLevelGeneratorView {
	
	//Attributes:
	private final static double HEALTH_BAR_WIDTH = 140;
	private final static double HEALTH_BAR_HEIGHT = 50;
	
	private Pane BOSS_LAYER = new Pane();
	private Pane CAINO_HEALTH_LAYER = new Pane();
	private Pane MOON_LAYER = new Pane();
	private Pane ASTEROID_LAYER = new Pane();
	
	private CainoView cainoView;
	
	private BossPurgatoryLevelGeneratorModel bossPurgatoryLevelGeneratorModel;
	
	//Cerbero Model Variables:
    private PurgatoryBossBackgroundView purgatoryBossBackgroundView;
    
	//Constructor:
    /**
	  * Constructor
	  * 
	  * @param sceneRoot
	  * @param levelScene
	  * @param stage
	  * @param menuScene
	  * @param purgatoryGameBossLevelModel
	  * 
	  */
	public BossPurgatoryLevelGeneratorView(Pane sceneRoot, Scene levelScene, Stage stage, Scene menuScene, BossPurgatoryLevelGeneratorModel purgatoryGameBossLevelModel) {
		super(sceneRoot, levelScene, stage, menuScene, purgatoryGameBossLevelModel);

		this.bossPurgatoryLevelGeneratorModel = purgatoryGameBossLevelModel;
		
		this.purgatoryBossBackgroundView = new PurgatoryBossBackgroundView(getBACKGROUND_LAYER(), purgatoryGameBossLevelModel.getBackgroundPatternModel());

		purgatoryBossBackgroundView = new PurgatoryBossBackgroundView(getBACKGROUND_LAYER(), purgatoryGameBossLevelModel.getBackgroundPatternModel());

		sceneRoot.getChildren().add( MOON_LAYER);
		sceneRoot.getChildren().add( BOSS_LAYER);
		sceneRoot.getChildren().add( CAINO_HEALTH_LAYER);
		sceneRoot.getChildren().add( ASTEROID_LAYER);
		
		Thread father = Thread.currentThread();
		this.cainoView = new CainoView(BOSS_LAYER, purgatoryGameBossLevelModel.getCainoModel(), (LuciferModel)purgatoryGameBossLevelModel.getLuciferBasicModel(), new MoonView(MOON_LAYER, purgatoryGameBossLevelModel.getCainoModel().getMoonModel()),new AsteroidView(ASTEROID_LAYER, purgatoryGameBossLevelModel.getCainoModel().getAsteroidModel()), new BossHealthView(CAINO_HEALTH_LAYER, HEALTH_BAR_WIDTH, HEALTH_BAR_HEIGHT), father);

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


	public Pane getASTEROID_LAYER() {
		return ASTEROID_LAYER;
	}


	public void setASTEROID_LAYER(Pane fASTEROID_LAYER) {
		ASTEROID_LAYER = fASTEROID_LAYER;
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
