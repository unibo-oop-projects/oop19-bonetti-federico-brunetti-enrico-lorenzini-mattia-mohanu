package ala.views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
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
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class GamePauseView{

	//Menu Button background
		private static final Image MENU_BUTTONS_BACKGROUND = new Image( DisplayManagerView.class.getResource( "/Menu_Button.jpg").toExternalForm());
		private BackgroundImage menuButtonImage=new BackgroundImage(MENU_BUTTONS_BACKGROUND, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
		private Background menuButtonBackground= new Background(menuButtonImage);
		
		private static final Image MAIN_MENU_BACKGROUND = new Image( DisplayManagerView.class.getResource( "/Menu_Background.jpg").toExternalForm());
		private BackgroundImage mainMenuImage=new BackgroundImage(MAIN_MENU_BACKGROUND, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
		private Background mainMenuBackground= new Background(mainMenuImage);
		
	private static final int BOX_SPACCING = 40;
	private static final int BOX_PADDING = 40;
	
	private Label message;
	private Button yes;
	private Button no;
	private HBox optionBox;
	private VBox mainPauseBox;
	private Scene exitLevelScene;
	
	public GamePauseView(Stage currentDisplayed, Scene mainMenuScene, Scene levelScene) {
		
		//Exit Label
		this.message = new Label();
		this.message.setText("Are you sure you want to close this level?");
		this.message.setFont(Font.font("Helvetica", FontWeight.BOLD,30));
		this.message.setStyle("-fx-background-color: rgba(100,100,100,0.7);" +
				"-fx-background-radius: 10;" +
				"-fx-opacity: 20;");
		this.message.setTextFill(Color.BLACK);
		
		//Exit level button
		this.yes = new Button("Yes");
		DisplayManagerView.buttonStyle(this.yes);
		this.yes.setBackground(this.menuButtonBackground);
		this.yes.setOnAction(e->currentDisplayed.setScene(mainMenuScene));
		
		//Return to level button
		this.no = new Button("No");
		DisplayManagerView.buttonStyle(this.no);
		this.no.setBackground(this.menuButtonBackground);
		this.no.setOnAction(e->currentDisplayed.setScene(levelScene));
		
		//yes && no box
		this.optionBox = new HBox(BOX_SPACCING);
		this.optionBox.getChildren().addAll(this.no, this.yes);
		this.optionBox.setAlignment(Pos.CENTER);
		
		//The main box which contains all the preview buttons.
		this.mainPauseBox = new VBox(BOX_SPACCING);
		this.mainPauseBox.getChildren().addAll(this.message, this.optionBox);
		this.mainPauseBox.setPadding(new Insets(BOX_PADDING));
		this.mainPauseBox.setAlignment(Pos.CENTER);
		this.mainPauseBox.setBackground(mainMenuBackground);
		
		//Exit level scene
		this.exitLevelScene = new Scene(this.mainPauseBox);
	}

	//Getter & Setter
	public  Scene getExitLevelScene() {
		return this.exitLevelScene;
	}
}
