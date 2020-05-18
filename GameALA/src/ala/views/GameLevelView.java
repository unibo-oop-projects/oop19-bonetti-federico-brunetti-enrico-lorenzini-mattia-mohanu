package ala.views;

import ala.models.DebugInformations;
import ala.models.GameLevelModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GameLevelView {

	//Attributes:
	//Game scene assigned to this level.
    private Scene gameLevelScene;

    private Stage stage;
    private Scene menuScene;
    
    //Input variable:
  	private InputManagerView inputManager;
  	
    //Lucifer variables:
    private Pane LUCIFER_LAYER = new Pane(); //Layer that contains every Lucifer related entities: attacks, himself, helath and stamina bars.
    private LuciferBasicView luciferView;
    Group level;//Root node.

    //Scenario variables:
    private Pane SCENARIO_LAYER = new Pane();//Layer that contains every static object on the screen: platforms, bonus objects.
       
    //Enemies Variables:
    private Pane ENEMIES_LAYER = new Pane();//Layer that contains all the things related to common enemies: themself and attacks
    private StandardEnemyView standardEnemyView;
    
    //Background variables:
    private Pane BACKGROUND_LAYER = new Pane();//Layer that contains all the backgrounds backgrounds.
    private BossBackgroundView bossBackgroundView;
    
    //Scenario variables:
    private HellPlatformView hellPlatformView;
    
    //Debug variables:
    private Pane DEBUG_LAYER = new Pane(); //Layer that contains some debug informations: current fps ratio
    private Label debugLabel;
    private DebugInformations debugInformations;
    
  	private GameLevelModel gameLevelModel;//It isn't accessible from out of the class because if the controller wants to access it schould go to dirce access the model without pass from the view.
  	
  	public GameLevelView(Group sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, GameLevelModel gameLevelModel) {
  		
  		
  		this.gameLevelModel = gameLevelModel;
  		
  		this.gameLevelScene = gameLevelScene;
    	this.stage = stage;
    	this.menuScene = menuScene;
    	
    	this.inputManager = new InputManagerView(gameLevelScene);
		this.inputManager.addListeners();
    	
    	//Set up background View components:
    	bossBackgroundView = new HellBossBackgroundView(BACKGROUND_LAYER);
		sceneRoot.getChildren().add( BACKGROUND_LAYER);
		
		//Set up Platform View component:
    	this.hellPlatformView = new HellPlatformView(SCENARIO_LAYER, this.gameLevelModel.getHellPlatformModel());//This will be a method that generate every platforms on the level.
    	sceneRoot.getChildren().add( SCENARIO_LAYER);
        
		
    	//Set up Lucifer View components:
    	this.luciferView = new LuciferBasicView(LUCIFER_LAYER, this.gameLevelModel.getLuciferModel());
    	sceneRoot.getChildren().add( LUCIFER_LAYER);
    	
		//Set up debug components:
    	this.debugInformations = new DebugInformations();
		debugLabel = new Label();
		debugLabel.setTextFill(Color.RED);
		DEBUG_LAYER.getChildren().add(debugLabel);
		sceneRoot.getChildren().add( DEBUG_LAYER);
		
		//Set up enemies components:
		this.standardEnemyView = new StandardEnemyView(ENEMIES_LAYER, this.gameLevelModel.getShootingEnemyModel());
		sceneRoot.getChildren().add( ENEMIES_LAYER);
		
  	}
  	
  	//Getters&Setters:
  	public InputManagerView getInputManager() {
		return inputManager;
	}

	public void setInputManager(InputManagerView inputManager) {
		this.inputManager = inputManager;
	}
	
	public Scene getGameLevelScene() {
		return gameLevelScene;
	}

	public void setGameLevelScene(Scene gameLevelScene) {
		this.gameLevelScene = gameLevelScene;
	}

	public Stage getStage() {
		return stage;
	}

	public void setStage(Stage stage) {
		this.stage = stage;
	}

	public Scene getMenuScene() {
		return menuScene;
	}

	public void setMenuScene(Scene menuScene) {
		this.menuScene = menuScene;
	}

	public LuciferBasicView getLuciferView() {
		return luciferView;
	}

	public void setLuciferView(LuciferBasicView luciferView) {
		this.luciferView = luciferView;
	}
	
	
	public BossBackgroundView getBossBackgroundView() {
		return bossBackgroundView;
	}

	public void setBossBackgroundView(BossBackgroundView bossBackgroundView) {
		this.bossBackgroundView = bossBackgroundView;
	}

	public HellPlatformView getHellPlatformView() {
		return hellPlatformView;
	}

	public void setHellPlatformView(HellPlatformView hellPlatformView) {
		this.hellPlatformView = hellPlatformView;
	}

	public Label getDebugLabel() {
		return debugLabel;
	}

	public void setDebugLabel(Label debugLabel) {
		this.debugLabel = debugLabel;
	}

	public GameLevelModel getGameLevelModel() {
		return gameLevelModel;
	}

	public void setGameLevelModel(GameLevelModel gameLevelModel) {
		this.gameLevelModel = gameLevelModel;
	}
	
	public DebugInformations getDebugInformations() {
		return debugInformations;
	}

	public void setDebugInformations(DebugInformations debugInformations) {
		this.debugInformations = debugInformations;
	}

	public StandardEnemyView getStandardEnemyView() {
		return standardEnemyView;
	}

	public void setStandardEnemyView(StandardEnemyView standardEnemyView) {
		this.standardEnemyView = standardEnemyView;
	}

	//Methods:
	public void backToMenuScene() {
		this.stage.setScene(this.menuScene);
	}
	
	
}
