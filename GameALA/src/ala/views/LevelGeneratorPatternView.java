package ala.views;

import java.util.ArrayList;
import java.util.List;

import ala.models.DebugInformations;
import ala.models.LevelGeneratorPatternModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class LevelGeneratorPatternView {

	//Attributes:
	//Game scene assigned to this level.
	private Group sceneRoot;
    private Scene gameLevelScene;

    private Stage stage;
    private Scene menuScene;
    
    //Input variable:
  	private InputManagerView inputManager;
  	
    //Lucifer variables:
    private Pane LUCIFER_LAYER = new Pane(); //Layer that contains every Lucifer related entities: attacks, himself, helath and stamina bars.
    private LuciferBasicView luciferBasicView;
    //Group level;//Root node. per me si puo levare da qui.

    //Scenario variables:
    private Pane SCENARIO_LAYER = new Pane();//Layer that contains every static object on the screen: platforms, bonus objects.
    private List<GameObjectView> staticObjectsInSceneViews;
    
    //Enemies Variables:
    private Pane ENEMIES_LAYER = new Pane();//Layer that contains all the things related to common enemies: themself and attacks
    private List<StandardEnemyView> standardEnemyViews;
    
    //Background variables:
    private Pane BACKGROUND_LAYER = new Pane();//Layer that contains all the backgrounds backgrounds.
    
    //Debug variables:
    private Pane DEBUG_LAYER = new Pane(); //Layer that contains some debug informations: current fps ratio
    private Label debugLabel;
    private DebugInformations debugInformations;
    
  	private LevelGeneratorPatternModel levelGeneratorPatternModel;//It isn't accessible from out of the class because if the controller wants to access it schould go to dirce access the model without pass from the view.
  	
  	private DrawNormalLevelView drawLevelView;
  	
  	public LevelGeneratorPatternView(Group sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, LevelGeneratorPatternModel levelGeneratorPatternModel) {
  		
  		this.standardEnemyViews = new ArrayList<StandardEnemyView>();
  		this.staticObjectsInSceneViews = new ArrayList<GameObjectView>();
  		this.luciferBasicView = new LuciferBasicView();

  		this.setLevelGeneratorPatternModel(levelGeneratorPatternModel);
  		
  		this.sceneRoot = sceneRoot;
  		this.gameLevelScene = gameLevelScene;
    	this.stage = stage;
    	this.menuScene = menuScene;
    	
    	this.inputManager = new InputManagerView(gameLevelScene);
		this.inputManager.addListeners();
    	
		//Set up debug components:
    	this.debugInformations = new DebugInformations();
		debugLabel = new Label();
		debugLabel.setTextFill(Color.RED);
		DEBUG_LAYER.getChildren().add(debugLabel);
		
		//Add all layers to the Scene
		addToScene();
		
		this.drawLevelView = new DrawNormalLevelView(SCENARIO_LAYER, ENEMIES_LAYER, LUCIFER_LAYER, this.levelGeneratorPatternModel.getDrawLevelModel(), this.getStaticObjectsInSceneViews(), this.getStandardEnemyViews(), this.luciferBasicView);
    	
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

	public Label getDebugLabel() {
		return debugLabel;
	}

	public void setDebugLabel(Label debugLabel) {
		this.debugLabel = debugLabel;
	}

	public DebugInformations getDebugInformations() {
		return debugInformations;
	}

	public void setDebugInformations(DebugInformations debugInformations) {
		this.debugInformations = debugInformations;
	}

	public Pane getLUCIFER_LAYER() {
		return LUCIFER_LAYER;
	}

	public Pane getSCENARIO_LAYER() {
		return SCENARIO_LAYER;
	}

	public List<GameObjectView> getStaticObjectsInSceneViews() {
		return staticObjectsInSceneViews;
	}

	public Pane getENEMIES_LAYER() {
		return ENEMIES_LAYER;
	}

	public List<StandardEnemyView> getStandardEnemyViews() {
		return standardEnemyViews;
	}

	public Pane getBACKGROUND_LAYER() {
		return BACKGROUND_LAYER;
	}

	public Pane getDEBUG_LAYER() {
		return DEBUG_LAYER;
	}

	public void setDEBUG_LAYER(Pane dEBUG_LAYER) {
		DEBUG_LAYER = dEBUG_LAYER;
	}

	public LevelGeneratorPatternModel getLevelGeneratorPatternModel() {
		return levelGeneratorPatternModel;
	}

	public void setLevelGeneratorPatternModel(LevelGeneratorPatternModel levelGeneratorPatternModel) {
		this.levelGeneratorPatternModel = levelGeneratorPatternModel;
	}
	
	public DrawNormalLevelView getDrawLevelView() {
		return drawLevelView;
	}

	//Methods:
	public void addToScene() {
		//Set up background View components:
		this.sceneRoot.getChildren().add( BACKGROUND_LAYER);
		
		//Set up the view scenario elements:
		this.sceneRoot.getChildren().add( SCENARIO_LAYER);
		
    	//Set up Lucifer View components:
		this.sceneRoot.getChildren().add( LUCIFER_LAYER);
    	
    	//Set up Debug View components:
		this.sceneRoot.getChildren().add( DEBUG_LAYER);
		
		//Set up enemies components:
		this.sceneRoot.getChildren().add( ENEMIES_LAYER);
	}
	
	public void backToMenuScene() {
		this.stage.setScene(this.menuScene);
	}

	
	
	
}
