package ala.views;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import ala.controllers.BossHellLevelGeneratorController;
import ala.controllers.BossParadiseLevelGeneratorController;
import ala.controllers.BossPurgatoryLevelGeneratorController;
import ala.controllers.NormalHellLevelGeneratorController;
import ala.controllers.NormalParadiseLevelGeneratorController;
import ala.controllers.NormalPurgatoryLevelGeneratorController;
import ala.models.CurrentLevelModel;
import ala.models.NormalHellLevelGeneratorModel;
import ala.models.NormalParadiseLevelGeneratorModel;
import ala.models.NormalPurgatoryLevelGeneratorModel;
import ala.models.BossHellLevelGeneratorModel;
import ala.models.BossParadiseLevelGeneratorModel;
import ala.models.BossPurgatoryLevelGeneratorModel;
import ala.models.SaveGameModel;

public class DisplayManagerView {	
	//GameLevel root node and scene:
		Group gameDemoLevelRoot = new Group();
		Scene gameDemoLevelScene = new Scene(this.gameDemoLevelRoot, SCENE_WIDTH, SCENE_HEIGHT);
	
	//Scene background 
	private static final Image MAIN_MENU_BACKGROUND = new Image( DisplayManagerView.class.getResource( "/Menu_Background.jpg").toExternalForm());
	private BackgroundImage mainMenuImage=new BackgroundImage(MAIN_MENU_BACKGROUND, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
	private Background mainMenuBackground= new Background(mainMenuImage);
	
	//Menu Button background
	private static final Image MENU_BUTTONS_BACKGROUND = new Image( DisplayManagerView.class.getResource( "/Menu_Button.jpg").toExternalForm());
	private BackgroundImage menuButtonImage=new BackgroundImage(MENU_BUTTONS_BACKGROUND, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
	private Background menuButtonBackground= new Background(menuButtonImage);
		
	//Hell Button background
	private static final Image HELL_BUTTONS_BACKGROUND = new Image( DisplayManagerView.class.getResource( "/Hell_Button.jpg").toExternalForm());
	private BackgroundImage hellButtonImage=new BackgroundImage(HELL_BUTTONS_BACKGROUND, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
	private Background hellButtonBackground= new Background(hellButtonImage);
	
	//Earthly Button background
	private static final Image EARTHLY_BUTTONS_BACKGROUND = new Image( DisplayManagerView.class.getResource( "/Earthly_Button.jpg").toExternalForm());
	private BackgroundImage earthlyButtonImage=new BackgroundImage(EARTHLY_BUTTONS_BACKGROUND, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
	private Background earthlyButtonBackground= new Background(earthlyButtonImage);
		
	//Heaven Button background
	private static final Image HEAVEN_BUTTONS_BACKGROUND = new Image( DisplayManagerView.class.getResource( "/Heaven_Button.jpg").toExternalForm());
	private BackgroundImage heavenButtonImage=new BackgroundImage(HEAVEN_BUTTONS_BACKGROUND, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
	private Background heavenButtonBackground= new Background(heavenButtonImage);
		
	//Attributes:
	private static final double SCENE_WIDTH = 1280;
    private static final double SCENE_HEIGHT = 720;
	private static final int BUTTON_WIDTH = 150;
	private static final int BUTTON_HEIGHT =40;
	
		//Save and load game
		private SaveGameModel game=new SaveGameModel();
	
		//Current level
		private List<Button> levelButtonList = new ArrayList<Button>();
		private CurrentLevelModel level=new CurrentLevelModel(this.levelButtonList);
		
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
	    	this.newGameButton.setBackground(this.menuButtonBackground);
			this.newGameButton.setOnAction(e->{
				currentDisplayed.setScene(this.chooseLevelMenuScene);
				this.level.setCurrentLevel(levelButtonList.indexOf(level1));
				this.level.unlock();
			});
			
			//Load game button: load the last save you did.
			this.loadGameButton = new Button("Load Game");
			this.buttonStyle(this.loadGameButton);
			this.loadGameButton.setBackground(this.menuButtonBackground);
			this.loadGameButton.setOnAction(e->{
				try {
					level.setCurrentLevel(game.loadGame());
				} catch (FileNotFoundException e1) {
					e1.printStackTrace();
				}
				this.level.unlock();
				currentDisplayed.setScene(this.chooseLevelMenuScene);
			});

			
			//Exit game button: to click if u want to go out to the application without clicking the red X.
			this.exitGameButton =new Button("Exit Game");
			this.buttonStyle(this.exitGameButton);
			this.exitGameButton.setBackground(this.menuButtonBackground);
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
			//Save game button
			this.saveGameButton = new Button("Save Game");
			this.buttonStyle(this.saveGameButton);
			this.saveGameButton.setBackground(this.menuButtonBackground);
			this.saveGameButton.setOnAction(e->game.saveGame(this.level));
			
			//Retrun to main menu Button
			this.mainMenuButton = new Button("Main Menu");
			this.buttonStyle(this.mainMenuButton);
			this.mainMenuButton.setBackground(this.menuButtonBackground);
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
			this.level1.setBackground(this.hellButtonBackground);
			levelButtonList.add(level1);
			this.level1.setOnAction(e->{
				NormalHellLevelGeneratorModel level1Model = new NormalHellLevelGeneratorModel(1);
				NormalHellLevelGeneratorView level1View = new NormalHellLevelGeneratorView(this.gameDemoLevelRoot,this.gameDemoLevelScene,currentDisplayed,this.chooseLevelMenuScene,level1Model);
				NormalHellLevelGeneratorController level1Controller = new NormalHellLevelGeneratorController(level1Model, level1View);
				currentDisplayed.setScene(gameDemoLevelScene);
				level1Controller.createGameLoop(this.level);
				
			});
			
			//level2
			this.level2=new Button("Level 2");
			this.buttonStyle(this.level2);
			this.level2.setBackground(this.hellButtonBackground);
			this.levelButtonList.add(level2);
			this.level2.setOnAction(e->{
				BossHellLevelGeneratorModel level2Model = new BossHellLevelGeneratorModel(2);
				BossHellLevelGeneratorView level2View = new BossHellLevelGeneratorView(this.gameDemoLevelRoot,this.gameDemoLevelScene,currentDisplayed,this.chooseLevelMenuScene, level2Model);
				BossHellLevelGeneratorController level2Controller = new BossHellLevelGeneratorController( level2Model, level2View);
				currentDisplayed.setScene(gameDemoLevelScene);
				level2Controller.createGameLoop(this.level);
				
			});
			
			//level3
			this.level3=new Button("Level 3");
			this.buttonStyle(this.level3);
			this.level3.setBackground(this.earthlyButtonBackground);
			this.levelButtonList.add(level3);
			this.level3.setOnAction(e->{
				NormalPurgatoryLevelGeneratorModel level3Model = new NormalPurgatoryLevelGeneratorModel(3);
				NormalPurgatoryLevelGeneratorView level3View = new NormalPurgatoryLevelGeneratorView(this.gameDemoLevelRoot,this.gameDemoLevelScene,currentDisplayed,this.chooseLevelMenuScene, level3Model);
				NormalPurgatoryLevelGeneratorController level3Controller = new NormalPurgatoryLevelGeneratorController(level3Model, level3View);
				currentDisplayed.setScene(gameDemoLevelScene);
				level3Controller.createGameLoop(this.level);
				
			});
			
			//level4
			this.level4=new Button("Level 4");
			this.buttonStyle(this.level4);
			this.level4.setBackground(this.earthlyButtonBackground);
			this.levelButtonList.add(level4);
			this.level4.setOnAction(e->{
				BossPurgatoryLevelGeneratorModel level4Model = new BossPurgatoryLevelGeneratorModel(4);
				BossPurgatoryLevelGeneratorView level4View = new BossPurgatoryLevelGeneratorView(this.gameDemoLevelRoot,this.gameDemoLevelScene,currentDisplayed,this.chooseLevelMenuScene, level4Model);
				BossPurgatoryLevelGeneratorController level4Controller = new BossPurgatoryLevelGeneratorController(level4Model, level4View);
				currentDisplayed.setScene(gameDemoLevelScene);
				level4Controller.createGameLoop(this.level);
			});
		
			
			//level5
			this.level5=new Button("Level 5");
			this.buttonStyle(this.level5);
			this.level5.setBackground(this.heavenButtonBackground);
			this.levelButtonList.add(level5);
			this.level5.setOnAction(e->{
				NormalParadiseLevelGeneratorModel level5Model = new NormalParadiseLevelGeneratorModel(5);
			    NormalParadiseLevelGeneratorView level5View = new NormalParadiseLevelGeneratorView(this.gameDemoLevelRoot,this.gameDemoLevelScene,currentDisplayed,this.chooseLevelMenuScene, level5Model);
			    NormalParadiseLevelGeneratorController level5Controller = new NormalParadiseLevelGeneratorController(level5Model, level5View);
			    currentDisplayed.setScene(gameDemoLevelScene);
			    level5Controller.createGameLoop(this.level);
		    });
			
			//level6
			this.level6=new Button("Level 6");
			this.buttonStyle(this.level6);
			this.level6.setBackground(this.heavenButtonBackground);
			this.levelButtonList.add(level6);
			this.level6.setOnAction(e-> {
			    BossParadiseLevelGeneratorModel level6Model = new BossParadiseLevelGeneratorModel(6);
		        BossParadiseLevelGeneratorView level6View = new BossParadiseLevelGeneratorView(this.gameDemoLevelRoot,this.gameDemoLevelScene,currentDisplayed,this.chooseLevelMenuScene, level6Model);
		        BossParadiseLevelGeneratorController level6Controller = new BossParadiseLevelGeneratorController(level6Model, level6View);
		        currentDisplayed.setScene(gameDemoLevelScene);
		        level6Controller.createGameLoop(this.level);
	        });
		
			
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
			//Exit Label
			this.exitGameLabel = new Label();
			this.exitGameLabel.setText("Are you sure you want to close the game?");
			this.exitGameLabel.setFont(Font.font("Helvetica", FontWeight.BOLD,30));
			this.exitGameLabel.setStyle("-fx-background-color: rgba(100,100,100,0.7);" +
					"-fx-background-radius: 10;" +
					"-fx-opacity: 20;");
			this.exitGameLabel.setTextFill(Color.BLACK);
			
			//Exit game button
			this.exitGameYes = new Button("Yes");
			this.buttonStyle(this.exitGameYes);
			this.exitGameYes.setBackground(this.menuButtonBackground);
			this.exitGameYes.setOnAction(e->currentDisplayed.close());
			
			//Return to menu button
			this.exitGameNo = new Button("No");
			this.buttonStyle(this.exitGameNo);
			this.exitGameNo.setBackground(this.menuButtonBackground);
			this.exitGameNo.setOnAction(e->currentDisplayed.setScene(this.mainMenuScene));
			
			//yes && no box
			this.exitGameHBox = new HBox(BUTTON_HEIGHT);
			this.exitGameHBox.getChildren().addAll(this.exitGameNo, this.exitGameYes);
			this.exitGameHBox.setAlignment(Pos.CENTER);
			
			//The main box which contains all the preview buttons.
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
		//Buttons styles
		public void buttonStyle(Button b){
			b.setMinSize( BUTTON_WIDTH, BUTTON_HEIGHT);
			b.setTextFill(Color.BLACK);
			b.setFont(Font.font("Helvetica", FontWeight.BOLD,20));
		
			//Button Shadow
			b.addEventHandler(MouseEvent.MOUSE_ENTERED,
			        new EventHandler<MouseEvent>() {
			          @Override
			          public void handle(MouseEvent e) {
			            b.setEffect(new DropShadow());
			          }
			        });
			    b.addEventHandler(MouseEvent.MOUSE_EXITED,
			        new EventHandler<MouseEvent>() {
			          @Override
			          public void handle(MouseEvent e) {
			            b.setEffect(null);
			          }
			        });
		}
		//----------------------------------------------

		//Getter & Setter
		public Scene getMainMenuScene() {
			return mainMenuScene;
		}
}
