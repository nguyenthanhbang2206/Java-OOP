package core;

import java.util.Scanner;

class Rectangle{
	private double width, height;
	private String color;
	public Rectangle() {
		
	}
	public Rectangle(double width, double height, String color) {
		super();
		this.width = width;
		this.height = height;
		this.color = color;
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
	public String getColor() {
		this.color = this.color.substring(0,1).toUpperCase() + this.color.substring(1).toLowerCase();
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public double findArea() {
		return this.height * this.width;
	}
	public double findPerimeter() {
		return (this.height + this.width) *2;
	}
	
}
public class KhaiBaoLopChuNhat {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double cd=sc.nextDouble();
		double cr=sc.nextDouble();
		String color=sc.next();
		if(cd <=0 || cr<=0) {
			System.out.println("INVALID");
		}
		else {
			Rectangle rectangle = new Rectangle(cd, cr, color);
			System.out.printf("%.0f %.0f %s", rectangle.findPerimeter() ,rectangle.findArea() ,rectangle.getColor());
		}
		
		sc.close();
	}
}
