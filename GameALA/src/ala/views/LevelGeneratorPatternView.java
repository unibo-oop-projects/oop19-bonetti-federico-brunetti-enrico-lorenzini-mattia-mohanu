package ala.views;

import java.util.ArrayList;
import java.util.List;
import ala.models.DebugInformations;
import ala.models.HellShootingEnemyModel;
import ala.models.HellShootingMiniBossModel;
import ala.models.HellWalkingEnemyModel;
import ala.models.HellWalkingMiniBossModel;
import ala.models.LevelGeneratorPatternModel;
import ala.models.LuciferBasicModel;
import ala.models.LuciferFlyModel;
import ala.models.LuciferModel;
import ala.models.ParadiseShootingEnemyModel;
import ala.models.ParadiseShootingMiniBossModel;
import ala.models.ParadiseWalkingEnemyModel;
import ala.models.ParadiseWalkingMiniBossModel;
import ala.models.PlatformModel;
import ala.models.PurgatoryShootingEnemyModel;
import ala.models.PurgatoryShootingMiniBossModel;
import ala.models.PurgatoryWalkingEnemyModel;
import ala.models.PurgatoryWalkingMiniBossModel;
import javafx.scene.Camera;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * LevelGeneratorPatternView class
 * 
 */
public class LevelGeneratorPatternView implements LevelGeneratorView {

	//Attributes:
	//Game scene assigned to this level.
	private Pane sceneRoot;
    private Scene gameLevelScene;

    private Camera luciferCamera = new PerspectiveCamera();
    private Stage stage;
    private Scene menuScene;
    
    //Input variable:
  	private InputManagerView inputManager;
  	
    //Lucifer variables:
    private Pane LUCIFER_LAYER = new Pane(); //Layer that contains every Lucifer related entities: attacks, himself, health and stamina bars.
    private LuciferBasicView luciferBasicView;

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
  	
  	//Constructor:
  	/**
	  * Constructor
	  * 
	  * @param sceneRoot
	  * @param gameLevelScene
	  * @param stage
	  * @param menuScene
	  * @param levelGeneratorPatternModel
	  * 
	  */
  	public LevelGeneratorPatternView(Pane sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, LevelGeneratorPatternModel levelGeneratorPatternModel) {
  		
  		this.standardEnemyViews = new ArrayList<StandardEnemyView>();
  		this.staticObjectsInSceneViews = new ArrayList<GameObjectView>();

  		this.levelGeneratorPatternModel = levelGeneratorPatternModel;
  		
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
		
		this.initContentView();
		
		//Add all layers to the Scene
		addToScene();
		
		gameLevelScene.setCamera(luciferCamera);
  	}
  	
  	//Methods:
  	/**
  	 * initialize game objects depending on level type
  	 * 
  	 */
  	 private void initContentView() {
     	//Enemies
         for(int i=0; i<this.levelGeneratorPatternModel.getStandardEnemyModels().size();i++) {
     		switch(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i).getType()) {
     		    case 3: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn walking enemy chunk
                               case 1: standardEnemyViews.add(new HellWalkingEnemyView(this.ENEMIES_LAYER,(HellWalkingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                               case 2: standardEnemyViews.add(new PurgatoryWalkingEnemyView(this.ENEMIES_LAYER,(PurgatoryWalkingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                               case 3: standardEnemyViews.add(new ParadiseWalkingEnemyView(this.ENEMIES_LAYER,(ParadiseWalkingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                          }
 	                     break;
                 case 4: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn shooting enemy chunk
                               case 1: standardEnemyViews.add(new HellShootingEnemyView(this.ENEMIES_LAYER,(HellShootingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                               case 2: standardEnemyViews.add(new PurgatoryShootingEnemyView(this.ENEMIES_LAYER,(PurgatoryShootingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                               case 3: standardEnemyViews.add(new ParadiseShootingEnemyView(this.ENEMIES_LAYER,(ParadiseShootingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                         }
                         break;
                 case 5: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn shooting enemy chunk
                               case 1: standardEnemyViews.add(new HellWalkingMiniBossView(this.ENEMIES_LAYER,(HellWalkingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                               case 2: standardEnemyViews.add(new PurgatoryWalkingMiniBossView(this.ENEMIES_LAYER,(PurgatoryWalkingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                               case 3: standardEnemyViews.add(new ParadiseWalkingMiniBossView(this.ENEMIES_LAYER,(ParadiseWalkingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                         }
                         break;
                 case 6: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn shooting enemy chunk
                               case 1: standardEnemyViews.add(new HellShootingMiniBossView(this.ENEMIES_LAYER,(HellShootingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                               case 2: standardEnemyViews.add(new PurgatoryShootingMiniBossView(this.ENEMIES_LAYER,(PurgatoryShootingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                               case 3: standardEnemyViews.add(new ParadiseShootingMiniBossView(this.ENEMIES_LAYER,(ParadiseShootingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i))));
                               break;
                         }
                         break;
     		}
 		 }
     
     	//Platforms
         for(int i=0; i<this.levelGeneratorPatternModel.getStaticObjectsInSceneModels().size();i++) {
 		    switch(this.levelGeneratorPatternModel.getStaticObjectsInSceneModels().get(i).getType()) {
 		        case 1: switch(this.levelGeneratorPatternModel.getLvlType()) {
 		        			case 1: this.staticObjectsInSceneViews.add(new HellPlatformView(this.SCENARIO_LAYER,(PlatformModel)(this.levelGeneratorPatternModel.getStaticObjectsInSceneModels().get(i))));
 		        					break;
 		        			case 2: this.staticObjectsInSceneViews.add(new PurgatoryPlatformView(this.SCENARIO_LAYER,(PlatformModel)(this.levelGeneratorPatternModel.getStaticObjectsInSceneModels().get(i))));
	        						break;
 		        		}
 		        case 2: //Bonus objectNot implemented yet.
 		                break;
 		    }
 	    }
         
         //Lucifer:
         switch(this.levelGeneratorPatternModel.getLvlType()) {
             case 1: this.luciferBasicView = new LuciferView( this.LUCIFER_LAYER, (LuciferModel)this.levelGeneratorPatternModel.getLuciferBasicModel());
             break;
             case 2: this.luciferBasicView = new LuciferView( this.LUCIFER_LAYER, (LuciferModel)this.levelGeneratorPatternModel.getLuciferBasicModel());
         	 break;
             case 3: this.luciferBasicView = new LuciferFlyView( this.LUCIFER_LAYER, (LuciferFlyModel)this.levelGeneratorPatternModel.getLuciferBasicModel());
         	 break;
         }
     }
  	 
  	//Getters&Setters:
  	public InputManagerView getInputManager() {
		return inputManager;
	}

	public Scene getGameLevelScene() {
		return gameLevelScene;
	}

	public Stage getStage() {
		return stage;
	}

	public Scene getMenuScene() {
		return menuScene;
	}

	public Label getDebugLabel() {
		return debugLabel;
	}

	public DebugInformations getDebugInformations() {
		return debugInformations;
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

	public LevelGeneratorPatternModel getLevelGeneratorPatternModel() {
		return levelGeneratorPatternModel;
	}

	public LuciferBasicView getLuciferBasicView() {
		return luciferBasicView;
	}

	public void setLevelGeneratorPatternModel(LevelGeneratorPatternModel levelGeneratorPatternModel) {
		this.levelGeneratorPatternModel = levelGeneratorPatternModel;
	}
	
	public Camera getLuciferCamera() {
		return luciferCamera;
	}
	

	//Methods:
	/**
	 * Add layers to scene
	 * 
	 */
	@Override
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
	
	/**
	 * Come back to menu scene
	 * 
	 */
	@Override
	public void backToMenuScene() {
		this.stage.setScene(DisplayManagerView.getEndLevelScene());
	}
	
	/**
	 * Move Camera fallowing Lucifer realtime position
	 * 
	 * @param luciferBasicModel
	 * 
	 */
	@Override
	public void moveCamera(LuciferBasicModel luciferBasicModel) {
		
		 this.luciferCamera.setTranslateY(-500 + luciferBasicModel.getY());
	}

	
	
	
}
