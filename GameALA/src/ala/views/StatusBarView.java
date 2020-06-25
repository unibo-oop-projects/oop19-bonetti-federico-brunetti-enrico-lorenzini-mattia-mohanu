package ala.views;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * StatusBarView class
 * 
 */
public class StatusBarView {
	//Attributes:
	private Rectangle bar;
	private double width;
	private double height;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param x
	  * @param y
	  * @param width
	  * @param height
	  * @param color
	  * 
	  */
	public StatusBarView(Pane layer, double x, double y, double width, double height, Color color) {
		this.bar = new Rectangle();
		this.bar.setWidth(width);
		this.bar.setHeight(height);
		
		this.bar.relocate(x, y);
		this.bar.setFill(color); 
		
		layer.getChildren().add(this.bar);
	}
	
	//Getters&Setters:
	public Rectangle getStatusBar() {
		return this.bar;
	}

	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}
	
	
	
}
