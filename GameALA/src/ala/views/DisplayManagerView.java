package ala.views;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ala.controllers.BossHellLevelGeneratorController;
import ala.controllers.BossParadiseLevelGeneratorController;
import ala.controllers.BossPurgatoryLevelGeneratorController;
import ala.models.CurrentLevelModel;
import ala.models.BossHellLevelGeneratorModel;
import ala.models.BossParadiseLevelGeneratorModel;
import ala.models.BossPurgatoryLevelGeneratorModel;
import ala.models.SaveGameModel;

public class DisplayManagerView {	
	//GameLevel root node and scene:
		Group gameDemoLevelRoot = new Group();
		Scene gameDemoLevelScene = new Scene(this.gameDemoLevelRoot, SCENE_WIDTH, SCENE_HEIGHT);
	
	//Scene background 
	private static final Image MAIN_MENU_BACKGROUND = new Image( DisplayManagerView.class.getResource( "/menuBackground.png").toExternalForm());
	private BackgroundImage mainMenuImage=new BackgroundImage(MAIN_MENU_BACKGROUND, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
	private Background mainMenuBackground= new Background(mainMenuImage);
	
	//Button background
	private static final Image BUTTONS_BACKGROUND = new Image( DisplayManagerView.class.getResource( "/button.gif").toExternalForm());
	private BackgroundImage buttonImage=new BackgroundImage(BUTTONS_BACKGROUND, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
	private Background buttonBackground= new Background(buttonImage);
	
	//Attributes:
	private static final double SCENE_WIDTH = 1280;
    private static final double SCENE_HEIGHT = 720;
	private static final int BUTTON_WIDTH = 150;
	private static final int BUTTON_HEIGHT =40;
	
	//Save and load game
	private SaveGameModel game=new SaveGameModel();
	
	//Current level
	private CurrentLevelModel level=new CurrentLevelModel();
		
		//Main Menu Contents:
		private Button newGameButton;
		private Button loadGameButton;
		private Button exitGameButton;
		private VBox mainMenuBox;
		//Create GameMenu scene:
		private Scene mainMenuScene;
		
		//Choose Level Menu contents:
		private Button saveGameButton;
		private Button mainMenuButton;
		private Button level1;
		private Button level2;
		private Button level3;
		private Button level4;
		private Button level5;
		private Button level6;
		private VBox chooseLevelMenuBox;
		private VBox chooseLevelLevelsBox;
		private HBox chooseLevelMainBox;
		//choose level Menu scene:
		private Scene chooseLevelMenuScene;
		
		//unlock levels:
		private List<Button> levelButtonList = new ArrayList<Button>();
		   
		//Exit Game Menu contents:
		private Label exitGameLabel;
		private Button exitGameYes;
		private Button exitGameNo;
		private HBox exitGameHBox;
		private VBox exitGameMainBox;
		//Exit Game Menu scene:
		private Scene exitGameMenuScene;
		//----------------------------------------------
		
		//Constructor
		public DisplayManagerView(Stage currentDisplayed) {
			
			//Create Main Menu:
	    	//New game button: start a new game.
	    	this.newGameButton = new Button("New Game");
	    	this.buttonStyle(this.newGameButton);
			this.newGameButton.setOnAction(e->{
				currentDisplayed.setScene(this.chooseLevelMenuScene);
				this.level.setCurrentLevel(levelButtonList.indexOf(level1));
				this.unlock();
			});
			
			//Load game button: load the last save you did.
			this.loadGameButton = new Button("Load Game");
			this.buttonStyle(this.loadGameButton);
			this.loadGameButton.setOnAction(e->{
				try {
					level.setCurrentLevel(game.loadGame());
				} catch (FileNotFoundException e1) {
					e1.printStackTrace();
				}
				this.unlock();
				currentDisplayed.setScene(this.chooseLevelMenuScene);
			});

			
			//Exit game button: to click if u want to go out to the application without clicking the red X.
			this.exitGameButton =new Button("Exit");
			this.buttonStyle(this.exitGameButton);
			this.exitGameButton.setOnAction(e->currentDisplayed.setScene(this.exitGameMenuScene));
			
			//The box which contains all the preview buttons.
			this.mainMenuBox = new VBox(BUTTON_HEIGHT);
			this.mainMenuBox.getChildren().addAll(this.newGameButton, this.loadGameButton, this.exitGameButton);
			this.mainMenuBox.setAlignment(Pos.CENTER);
			this.mainMenuBox.setBackground(mainMenuBackground);
			
			//Main Menu Scene
			this.mainMenuScene= new Scene(this.mainMenuBox, SCENE_WIDTH,  SCENE_HEIGHT);
			
			//----------------------------------------------
			
			//Create choose level menu:
			
			this.saveGameButton = new Button("Save Game");
			this.buttonStyle(this.saveGameButton);
			this.saveGameButton.setOnAction(e->game.saveGame(level));
			
			this.mainMenuButton = new Button("Main Menu");
			this.buttonStyle(this.mainMenuButton);
			this.mainMenuButton.setOnAction(e->currentDisplayed.setScene(this.mainMenuScene));
			
			//Menu box (left)
			this.chooseLevelMenuBox = new VBox(BUTTON_HEIGHT);
			this.chooseLevelMenuBox.getChildren().addAll(this.saveGameButton, this.mainMenuButton);
			this.chooseLevelMenuBox.setPadding(new Insets(BUTTON_WIDTH));
			this.chooseLevelMenuBox.setAlignment(Pos.BASELINE_LEFT);
			
			//List of levels
			//level1
			this.level1=new Button("Level 1");
			this.buttonStyle(this.level1);
			levelButtonList.add(level1);
			this.level1.setOnAction(e->{
				BossHellLevelGeneratorModel demoBossFightModel = new BossHellLevelGeneratorModel();
				BossHellLevelGeneratorView demoBossFightView = new BossHellLevelGeneratorView(this.gameDemoLevelRoot,this.gameDemoLevelScene,currentDisplayed,this.chooseLevelMenuScene,demoBossFightModel);
				BossHellLevelGeneratorController demoBossFightController = new BossHellLevelGeneratorController(demoBossFightModel, demoBossFightView);
				currentDisplayed.setScene(gameDemoLevelScene);
				demoBossFightController.createGameLoop();
				
				level.setCurrentLevel(levelButtonList.indexOf(level2));
				this.unlock();
			});
			
			//level2
			this.level2=new Button("Level 2");
			this.buttonStyle(this.level2);
			this.levelButtonList.add(level2);
			this.level2.setOnAction(e->unlock());
			this.level2.setOnAction(e->{
				BossParadiseLevelGeneratorModel demoBossFightModel = new BossParadiseLevelGeneratorModel();
				BossParadiseLevelGeneratorView demoBossFightView = new BossParadiseLevelGeneratorView(this.gameDemoLevelRoot,this.gameDemoLevelScene,currentDisplayed,this.chooseLevelMenuScene,demoBossFightModel);
				BossParadiseLevelGeneratorController demoBossFightController = new BossParadiseLevelGeneratorController(demoBossFightModel, demoBossFightView);
				currentDisplayed.setScene(gameDemoLevelScene);
				demoBossFightController.createGameLoop();
				
				level.setCurrentLevel(levelButtonList.indexOf(level3));
				this.unlock();
			});
			
			//level3
			this.level3=new Button("Level 3");
			this.buttonStyle(this.level3);
			this.levelButtonList.add(level3);
			this.level3.setOnAction(e->unlock());
			this.level3.setOnAction(e->{
				BossPurgatoryLevelGeneratorModel demoBossFightModel = new BossPurgatoryLevelGeneratorModel();
				BossPurgatoryLevelGeneratorView demoBossFightView = new BossPurgatoryLevelGeneratorView(this.gameDemoLevelRoot,this.gameDemoLevelScene,currentDisplayed,this.chooseLevelMenuScene,demoBossFightModel);
				BossPurgatoryLevelGeneratorController demoBossFightController = new BossPurgatoryLevelGeneratorController(demoBossFightModel, demoBossFightView);
				currentDisplayed.setScene(gameDemoLevelScene);
				demoBossFightController.createGameLoop();
				
				level.setCurrentLevel(levelButtonList.indexOf(level4));
				this.unlock();
			});
			
			//level4
			this.level4=new Button("Level 4");
			this.buttonStyle(this.level4);
			this.levelButtonList.add(level4);
			this.level4.setOnAction(e->unlock());
		
			
			//level5
			this.level5=new Button("Level 5");
			this.buttonStyle(this.level5);
			this.levelButtonList.add(level5);
			this.level5.setOnAction(e->unlock());
			
			//level6
			this.level6=new Button("Level 6");
			this.buttonStyle(this.level6);
			this.levelButtonList.add(level6);
			this.level6.setOnAction(e->unlock());
			this.unlock();
			
			//Level box (right)
			this.chooseLevelLevelsBox=new VBox(BUTTON_HEIGHT);
			this.chooseLevelLevelsBox.getChildren().addAll(this.level6,this.level5,this.level4,this.level3,this.level2,this.level1);
			this.chooseLevelLevelsBox.setPadding(new Insets(BUTTON_WIDTH));
			this.chooseLevelLevelsBox.setAlignment(Pos.TOP_LEFT);
			
			//Level Main Box
			this.chooseLevelMainBox= new HBox(BUTTON_HEIGHT);
			this.chooseLevelMainBox.getChildren().addAll(this.chooseLevelMenuBox,this.chooseLevelLevelsBox);
			this.chooseLevelMainBox.setPadding(new Insets(BUTTON_WIDTH));
			this.chooseLevelMainBox.setAlignment(Pos.CENTER);
			this.chooseLevelMainBox.setBackground(mainMenuBackground);
			
			//Choose level Scene
			this.chooseLevelMenuScene  = new Scene(this.chooseLevelMainBox, SCENE_WIDTH, SCENE_HEIGHT);
			//----------------------------------------------
			
			//Create the exit to game menu:
			
			this.exitGameLabel = new Label();
			this.exitGameLabel.setText("Are you sure you want to close Apocalypse Lucifero Acclamat?");
			this.exitGameLabel.setFont(new Font("Times New Roman",24));
			this.exitGameLabel.setTextFill(Color.BLACK);
			
			this.exitGameYes = new Button("Yes");
			this.buttonStyle(this.exitGameYes);
			this.exitGameYes.setOnAction(e->currentDisplayed.close());
			
			this.exitGameNo = new Button("No");
			this.buttonStyle(this.exitGameNo);
			this.exitGameNo.setOnAction(e->currentDisplayed.setScene(this.mainMenuScene));
			
			//yes && no box
			this.exitGameHBox = new HBox(BUTTON_HEIGHT);
			this.exitGameHBox.getChildren().addAll(this.exitGameNo, this.exitGameYes);
			this.exitGameHBox.setAlignment(Pos.CENTER);
			
			//The box which contains all the preview buttons.
			this.exitGameMainBox = new VBox(BUTTON_HEIGHT);
			this.exitGameMainBox.getChildren().addAll(this.exitGameLabel, this.exitGameHBox);
			this.exitGameMainBox.setPadding(new Insets(BUTTON_WIDTH));
			this.exitGameMainBox.setAlignment(Pos.CENTER);
			this.exitGameMainBox.setBackground(mainMenuBackground);
			
			//Exit scene
			this.exitGameMenuScene = new Scene(exitGameMainBox, SCENE_WIDTH, SCENE_HEIGHT);
		}
		//----------------------------------------------
		
		//Methods
		//Unlock a button method
		private void unlock() {
			levelButtonList.forEach(e->{
				if (level.getCurrentLevel()>=levelButtonList.indexOf(e)) {
					e.setDisable(false);
			} else {
				e.setDisable(true);
				}
			});
		}
		
		//Buttons style
		public void buttonStyle(Button b){
			b.setMinSize( BUTTON_WIDTH, BUTTON_HEIGHT);
			b.setBackground(buttonBackground);
			b.setTextFill(Color.BLACK);
			b.setStyle("-fx-font-size: 2em;");
		}
		//----------------------------------------------

		//Getter & Setter
		public Scene getMainMenuScene() {
			return mainMenuScene;
		}
}
