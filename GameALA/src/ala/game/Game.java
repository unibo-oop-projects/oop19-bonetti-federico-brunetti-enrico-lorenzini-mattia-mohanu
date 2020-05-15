package ala.game;
 
import ala.models.DisplayManagerModel;
import javafx.application.Application;
import javafx.stage.Stage;



public class Game extends Application {
	 @Override
	 public void start(Stage primaryStage) {
	  try {
	
		   DisplayManagerModel menuManagerModel = new DisplayManagerModel(primaryStage);

		   // show stage
		   primaryStage.setTitle("Apocalypsis Lucifer Acclamat");
		   primaryStage.setScene(menuManagerModel.getMainMenuScene());
		   primaryStage.show();
		
		  
		   
		   
		   
		  } catch(Exception e) {
		   e.printStackTrace();
		  }
	 }

	 public static void main(String[] args) {
	  launch(args);
	 }

	
}