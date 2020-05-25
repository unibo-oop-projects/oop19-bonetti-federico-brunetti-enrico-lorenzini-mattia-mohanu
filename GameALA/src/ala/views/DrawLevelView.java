package ala.views;

import java.util.List;
import ala.models.DrawLevelModel;
import ala.models.PlatformModel;
import ala.models.ParadiseShootingEnemyModel;
import ala.views.ParadiseShootingEnemyView;
import javafx.scene.layout.Pane;

public class DrawLevelView {
	
	private DrawLevelModel drawLevelModel;
	private List<GameObjectView> staticObjectsInSceneViews;

	private List<StandardEnemyView> aliveCharactersInSceneViews;
	private Pane enemiesPane;
	private Pane platformPane;
	
	//private Pane appRoot = new Pane();
    //private Pane gameRoot = new Pane();
	
	public DrawLevelView(Pane enemiesPane, Pane platformPane, DrawLevelModel drawLevelModel,List<GameObjectView> staticObjectsInSceneView,List<StandardEnemyView> aliveCharactersInSceneView) {
		this.enemiesPane = enemiesPane;
		this.platformPane = platformPane;
		this.drawLevelModel = drawLevelModel;
		this.staticObjectsInSceneViews = staticObjectsInSceneView;
		this.aliveCharactersInSceneViews = aliveCharactersInSceneView;
		
		this.initContentView();
	}

    private void initContentView() {
    	
    	//Enemies
    for(int i=0; i<this.drawLevelModel.getAliveCharactersInSceneModels().size();i++) {
    		switch(this.drawLevelModel.getAliveCharactersInSceneModels().get(i).getType()) {
    		case "Shooting Angel":
    			this.aliveCharactersInSceneViews.add(new ParadiseShootingEnemyView(this.enemiesPane,(ParadiseShootingEnemyModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i))));
    			break;
    		//ecc... for all enemies
    			
    		}
		}
    
    	//Platforms
    for(int i=0; i<this.drawLevelModel.getStaticObjectsInSceneModels().size();i++) {
		switch(this.drawLevelModel.getStaticObjectsInSceneModels().get(i).getType()) {
		case "Platform":
			this.staticObjectsInSceneViews.add(new HellPlatformView(this.platformPane,(PlatformModel)(this.drawLevelModel.getStaticObjectsInSceneModels().get(i))));
			break;
		//ecc... for all enemies
			
		}
	}
    /*
        player.translateXProperty().addListener((obs, old, newValue) -> {
            int offset = newValue.intValue();

            if (offset > 640 && offset < levelWidth - 640) {
                gameRoot.setLayoutX(-(offset - 640));
            }
        });

        appRoot.getChildren().addAll(bg, gameRoot);*/
    }

    //Getter & Setter
    public List<GameObjectView> getStaticObjectsInSceneViews() {
		return staticObjectsInSceneViews;
	}

	public List<StandardEnemyView> getAliveCharactersInSceneViews() {
		return aliveCharactersInSceneViews;
	}
    
}
