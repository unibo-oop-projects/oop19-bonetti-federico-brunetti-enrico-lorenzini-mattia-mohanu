package ala.views;

import ala.models.LuciferBasicModel;
import ala.models.LuciferModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class LuciferBasicView extends GameObjectAliveView{
	//Attributes:
    //Standard Lucifer sprites
    private static final Image IMG_LUCIFER_CALM_POSE_RIGHT = new Image(LuciferBasicView.class.getResource("/LuciferCalmPoseRight.gif").toExternalForm());//Initial Pose.
	private static final Image IMG_LUCIFER_CALM_POSE_LEFT = new Image(LuciferBasicView.class.getResource( "/LuciferCalmPoseLeft.gif").toExternalForm());
    private static final Image IMG_LUCIFER_WALK_LEFT = new Image(LuciferBasicView.class.getResource( "/LuciferWalkLeft.gif").toExternalForm());
    private static final Image IMG_LUCIFER_WALK_RIGHT = new Image(LuciferBasicView.class.getResource( "/LuciferWalkRight.gif").toExternalForm());
    private static final Image IMG_LUCIFER_FIREBALL_LEFT = new Image(LuciferBasicView.class.getResource( "/LuciferFireballLeft.gif").toExternalForm());
    private static final Image IMG_LUCIFER_FIREBALL_RIGHT = new Image(LuciferBasicView.class.getResource( "/LuciferFireballRight.gif").toExternalForm());
    private static final Image IMG_LUCIFER_SCRATCH_LEFT = new Image(LuciferBasicView.class.getResource( "/LuciferScratchLeft.gif").toExternalForm());
    private static final Image IMG_LUCIFER_SCRATCH_RIGHT = new Image(LuciferBasicView.class.getResource( "/LuciferScratchRight.gif").toExternalForm());
    
    //Flying Lucifer sprites
    private static final Image IMG_LUCIFER_FLY = new Image(LuciferBasicView.class.getResource( "/LuciferFly.gif").toExternalForm());
	private static final Image IMG_LUCIFER_FLY_SCRATCH = new Image(LuciferBasicView.class.getResource( "/LuciferFlyScratch.gif").toExternalForm());
	private static final Image IMG_LUCIFER_FLY_FIREBALL = new Image(LuciferBasicView.class.getResource( "/LuciferFlyFireball.gif").toExternalForm());
    
	private static final double X_BARS_POSITION = 10;
    private static final double Y_HEALTH_BAR_POSITION = 650;
    private static final double Y_STAMINA_BAR_POSITION = 670;    
    
    private LuciferModel luciferModel;
    private LuciferBasicModel luciferBasicModel;
    LuciferHealthView luciferHealthView;
    LuciferStaminaView luciferStaminaView;
    
    public LuciferBasicView(Pane layer, LuciferModel luciferModel) {
    	super(layer, IMG_LUCIFER_CALM_POSE_RIGHT, luciferModel);
    	this.luciferModel = luciferModel;
    	this.luciferHealthView = new LuciferHealthView(layer, X_BARS_POSITION, Y_HEALTH_BAR_POSITION); //change the zero
    	this.luciferStaminaView = new LuciferStaminaView(layer, X_BARS_POSITION, Y_STAMINA_BAR_POSITION);
    }
    
    public LuciferBasicView(Pane layer, LuciferBasicModel luciferBasicModel) {
    	super(layer, IMG_LUCIFER_CALM_POSE_RIGHT, luciferBasicModel);
    	this.luciferBasicModel = luciferBasicModel;
    	this.luciferHealthView = new LuciferHealthView(layer, X_BARS_POSITION, Y_HEALTH_BAR_POSITION); //change the zero
    	this.luciferStaminaView = new LuciferStaminaView(layer, X_BARS_POSITION, Y_STAMINA_BAR_POSITION);
    }
    
    //Getters&Setters: 
    public void setImgLuciferWalkLeft() {
    	this.getImageView().setImage(IMG_LUCIFER_WALK_LEFT);
    }
    
    public void setImgLuciferWalkRight() {
    	this.getImageView().setImage(IMG_LUCIFER_WALK_RIGHT);    	
    }
    
    public void setImgLuciferCalmPosRight() {
    	this.getImageView().setImage(IMG_LUCIFER_CALM_POSE_RIGHT);  
    }
    
    public void setImgLuciferCalmPosLeft() {
    	this.getImageView().setImage(IMG_LUCIFER_CALM_POSE_LEFT);  
    }
    
    public void setImgLuciferFireballRight() {
    	this.getImageView().setImage(IMG_LUCIFER_FIREBALL_RIGHT);  
    }
    
    public void setImgLuciferFireballLeft() {
    	this.getImageView().setImage(IMG_LUCIFER_FIREBALL_LEFT);  
    }
    
    public void setImgLuciferScratchRight() {
    	this.getImageView().setImage(IMG_LUCIFER_SCRATCH_RIGHT);  
    }
    
    public void setImgLuciferScratchLeft() {
    	this.getImageView().setImage(IMG_LUCIFER_SCRATCH_LEFT);  
    }
    
    public void luciferFly() {
    	this.getImageView().setImage(IMG_LUCIFER_FLY);
    }
    
    public void luciferFlyScratch() {
    	this.getImageView().setImage(IMG_LUCIFER_FLY_SCRATCH);    	
    }
    
    public void luciferFlyFireball() {
    	this.getImageView().setImage(IMG_LUCIFER_FLY_FIREBALL);  
    }
    
    public static Image getImgLuciferCalmPoseRight() {
		return IMG_LUCIFER_CALM_POSE_RIGHT;
	}

	public static Image getImgLuciferCalmPoseLeft() {
		return IMG_LUCIFER_CALM_POSE_LEFT;
	}

	public static Image getImgLuciferWalkLeft() {
		return IMG_LUCIFER_WALK_LEFT;
	}

	public static Image getImgLuciferWalkRight() {
		return IMG_LUCIFER_WALK_RIGHT;
	}

	public static Image getImgLuciferFireballLeft() {
		return IMG_LUCIFER_FIREBALL_LEFT;
	}

	public static Image getImgLuciferFireballRight() {
		return IMG_LUCIFER_FIREBALL_RIGHT;
	}

	public static Image getImgLuciferScratchLeft() {
		return IMG_LUCIFER_SCRATCH_LEFT;
	}

	public static Image getImgLuciferScratchRight() {
		return IMG_LUCIFER_SCRATCH_RIGHT;
	}
	
	public static Image getImgLuciferFly() {
		return IMG_LUCIFER_FLY;
	}

	public static Image getImgLuciferFlyScratch() {
		return IMG_LUCIFER_FLY_SCRATCH;
	}

	public static Image getImgLuciferFlyFireball() {
		return IMG_LUCIFER_FLY_FIREBALL;
	}
	
	public LuciferModel getLuciferModel() {
		return luciferModel;
	}

	public void setLuciferModel(LuciferModel luciferModel) {
		this.luciferModel = luciferModel;
	}

	public LuciferBasicModel getLuciferFlyModel() {
		return luciferBasicModel;
	}

	public void setLuciferFlyModel(LuciferBasicModel luciferFlyModel) {
		this.luciferBasicModel = luciferFlyModel;
	}

	public LuciferHealthView getLuciferHealthView() {
		return luciferHealthView;
	}

	public LuciferStaminaView getLuciferStaminaView() {
		return luciferStaminaView;
	}

	//Methods:
	public void incrementStaminaBar() {
		//this.getstamina.getQuadStamina().setWidth(stamina.getQuadStamina().getWidth()+1);
	}
	
	public boolean luciferDirection() {//true RIGHT | false LEFT
		return (this.getImageView().getImage().equals(IMG_LUCIFER_CALM_POSE_RIGHT) || this.getImageView().getImage().equals(IMG_LUCIFER_WALK_RIGHT) || this.getImageView().getImage().equals(IMG_LUCIFER_FIREBALL_RIGHT) || this.getImageView().getImage().equals(IMG_LUCIFER_SCRATCH_RIGHT));
	}
}
