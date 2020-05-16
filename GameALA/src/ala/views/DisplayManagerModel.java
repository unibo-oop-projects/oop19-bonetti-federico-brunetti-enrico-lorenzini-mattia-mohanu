package ala.views;

import ala.controllers.GameBossLevelController;
import ala.models.GameBossLevelModel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;


public class DisplayManagerModel {
	//Attributes:
	private static final double SCENE_WIDTH = 1280;
    private static final double SCENE_HEIGHT = 720;
	private static final int BUTTON_WIDTH = 150;
	private static final int BUTTON_HEIGHT = 40;
	
	//GameLevel root node and scene:
	Group gameDemoLevelRoot = new Group();
	Scene gameDemoLevelScene = new Scene(this.gameDemoLevelRoot, SCENE_WIDTH, SCENE_HEIGHT);
	
	//create GameMenu root node and scene:
	Group mainMenuRoot = new Group();
	Scene mainMenuScene = new Scene(this.mainMenuRoot, SCENE_WIDTH,  SCENE_HEIGHT);
	//Main Menu Contents:
	private Button newGameButton;
	private Button loadGameButton;
	private Button exitGameButton;
	private VBox mainMenuBox;
	
	//choose level Menu root and scene:
	Group chooseLevelMenuRoot = new Group();
	Scene chooseLevelMenuScene  = new Scene(this.chooseLevelMenuRoot, SCENE_WIDTH, SCENE_HEIGHT);
	//Choose Level Menu contents:
	Button saveGameButton;
	Button mainMenuButton;
	VBox chooseLevelMenuBox;
	HBox chooseLevelHBox;//che roba è?
	   
	//Exit Game Menu root and scene:
	private Group exitGameMenuRoot = new Group();
	private Scene exitGameMenuScene = new Scene(exitGameMenuRoot, SCENE_WIDTH, SCENE_HEIGHT);
	//Exit Game Menu contents:
	private Label exitGameMenuLabel;
	private Button exitGameMenuyYes;
	private Button exitGameMenuNo;
	private HBox exitGameMenuHBox;//che roba é?
	private VBox exitGameMenuBox;
	
	private Stage stage;

    //Constructor:
    public DisplayManagerModel(Stage currentDisplayed) {
    	
    	//Create Main Menu:
    	//New game button: start a new game.
    	stage = currentDisplayed;

    	this.newGameButton = new Button("New Game");
		this.newGameButton.setMinSize(BUTTON_WIDTH, BUTTON_HEIGHT);
		this.newGameButton.setOnAction(e->{
		    //CerberoCreator cerberoCreator = new cerberoCreator();
			GameBossLevelModel demoBossFightModel = new GameBossLevelModel();
			GameBossLevelView demoBossfightView = new GameBossLevelView(this.gameDemoLevelRoot, this.gameDemoLevelScene, currentDisplayed, this.mainMenuScene, demoBossFightModel);
			GameBossLevelController demoBossFightController = new GameBossLevelController(demoBossFightModel, demoBossfightView);
	        currentDisplayed.setScene(this.gameDemoLevelScene);
		    //Create the gameLevel structure for Inferno Boss fight demo:
		    demoBossFightController.createGameLoop();

		});

		//Load game button: load the last save you did.
		this.loadGameButton = new Button("Load Game (coming soon)");
		this.loadGameButton.setMinSize(BUTTON_WIDTH, BUTTON_HEIGHT);
		
		//Exit game button: to click if u want to go out to the application without clicking the red X.
		this.exitGameButton = new Button("Exit");
		this.exitGameButton.setMinSize(BUTTON_WIDTH, BUTTON_HEIGHT);
		this.exitGameButton.setOnAction(e->currentDisplayed.setScene(this.exitGameMenuScene));
		
		//The box which contains all the preview buttons.
		this.mainMenuBox = new VBox(BUTTON_HEIGHT);
		this.mainMenuBox.getChildren().addAll(this.newGameButton, this.loadGameButton, this.exitGameButton);
		this.mainMenuBox.setAlignment(Pos.CENTER);
		
		//Add the mainMenuBox to the mainMenuScene:
		this.mainMenuRoot.getChildren().add(mainMenuBox);
		//----------------------------------------------
		
		//Create choose level menu:
		
		this.saveGameButton = new Button("Save Game");
		this.saveGameButton.setMinSize(BUTTON_WIDTH, BUTTON_HEIGHT);
		
		this.mainMenuButton = new Button("Main Menu");
		this.mainMenuButton.setMinSize(BUTTON_WIDTH, BUTTON_HEIGHT);
		this.mainMenuButton.setOnAction(e->currentDisplayed.setScene(this.mainMenuScene));
		
		//Menu box (left)
		this.chooseLevelMenuBox = new VBox(BUTTON_HEIGHT);
		this.chooseLevelMenuBox.getChildren().addAll(this.saveGameButton, this.mainMenuButton);
		this.chooseLevelMenuBox.setPadding(new Insets(BUTTON_WIDTH));
		this.chooseLevelMenuBox.setAlignment(Pos.TOP_LEFT);
		
		//Level box (right)
		//VBox levelsBox = new VBox(BUTTON_HEIGHT);
		//levelsBox = Levels.levels(window,w,h);
		
		//The box which contains all the preview buttons.
		this.chooseLevelHBox = new HBox(BUTTON_WIDTH);
		//generalBox.getChildren().addAll(menuBox,levelsBox);
		this.chooseLevelHBox.setPadding(new Insets(BUTTON_WIDTH));
		this.chooseLevelHBox.setAlignment(Pos.CENTER);
		
		//Add the mainMenuBox to the mainMenuScene:
		this.chooseLevelMenuRoot.getChildren().add(this.chooseLevelHBox);
		//----------------------------------------------
		
		//Create the exit to game menu:
		
		this.exitGameMenuLabel = new Label();
		this.exitGameMenuLabel.setText("Are you sure you want to close Apocalypse Lucifero Acclamat?");
		
		this.exitGameMenuyYes = new Button("Yes");
		this.exitGameMenuyYes.setMinSize( BUTTON_WIDTH, BUTTON_HEIGHT);
		this.exitGameMenuyYes.setOnAction(e->currentDisplayed.close());
		
		this.exitGameMenuNo = new Button("No");
		this.exitGameMenuNo.setMinSize( BUTTON_WIDTH, BUTTON_HEIGHT);
		this.exitGameMenuNo.setOnAction(e->currentDisplayed.setScene(this.mainMenuScene));
		
		//yes && no box
		this.exitGameMenuHBox = new HBox(BUTTON_HEIGHT);
		this.exitGameMenuHBox.getChildren().addAll(this.exitGameMenuNo, this.exitGameMenuyYes);
		this.exitGameMenuHBox.setAlignment(Pos.CENTER);
		
		//The box which contains all the preview buttons.
		this.exitGameMenuBox = new VBox(BUTTON_HEIGHT);
		this.exitGameMenuBox.getChildren().addAll(this.exitGameMenuLabel, this.exitGameMenuHBox);
		this.exitGameMenuBox.setAlignment(Pos.CENTER);
		
		//Add the mainMenuBox to the mainMenuScene:
		this.exitGameMenuRoot.getChildren().add(this.exitGameMenuBox);
		
		
    }

    //Getters&Setters:
    public Group getGameDemoLevelRoot() {
		return gameDemoLevelRoot;
	}

	public void setGameDemoLevelRoot(Group gameDemoLevelRoot) {
		this.gameDemoLevelRoot = gameDemoLevelRoot;
	}
	
	public Scene getGameDemoLevelScene() {
		return gameDemoLevelScene;
	}

	public void setGameDemoLevelScene(Scene gameDemoLevelScene) {
		this.gameDemoLevelScene = gameDemoLevelScene;
	}

	public Scene getMainMenuScene() {
		return mainMenuScene;
	}

	public void setMainMenuScene(Scene mainMenuScene) {
		this.mainMenuScene = mainMenuScene;
	}

	public Scene getChooseLevelMenuScene() {
		return chooseLevelMenuScene;
	}

	public void setChooseLevelMenuScene(Scene chooseLevelMenuScene) {
		this.chooseLevelMenuScene = chooseLevelMenuScene;
	}

	public Scene getExitGameMenuScene() {
		return exitGameMenuScene;
	}

	public void setExitGameMenuScene(Scene exitGameMenuScene) {
		this.exitGameMenuScene = exitGameMenuScene;
	}

	public Stage getStage() {
		return stage;
	}

	public void setStage(Stage stage) {
		this.stage = stage;
	}
	
}
