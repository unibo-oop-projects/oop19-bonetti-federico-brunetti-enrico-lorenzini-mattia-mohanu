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
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 
 */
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
	private Button ok;
	private VBox mainPauseBox;
	private Scene exitLevelScene;
	
	public GamePauseView(Stage currentDisplayed, Scene mainMenuScene) {
		
		//Back to menu label
		this.message = new Label();
		this.message.setText("Are you sure you want to close the game?");
		DisplayManagerView.labelStyle(this.message);
		
		//Back to menu button
		this.ok = new Button("OK");
		DisplayManagerView.buttonStyle(this.ok);
		this.ok.setBackground(this.menuButtonBackground);
		this.ok.setOnAction(e->currentDisplayed.setScene(mainMenuScene));
		
		//The main box which contains all the preview buttons.
		this.mainPauseBox = new VBox(BOX_SPACCING);
		this.mainPauseBox.getChildren().addAll(this.message, this.ok);
		this.mainPauseBox.setPadding(new Insets(BOX_PADDING));
		this.mainPauseBox.setAlignment(Pos.CENTER);
		this.mainPauseBox.setBackground(mainMenuBackground);
		
		//Exit scene
		this.exitLevelScene = new Scene(this.mainPauseBox);
	}

	public Scene getExitLevelScene() {
		return exitLevelScene;
	}
}
