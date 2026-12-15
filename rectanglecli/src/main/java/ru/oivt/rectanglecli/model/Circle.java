package ru.oivt.rectanglecli.model;

public class Circle {
	
	private double r;
	
	public Circle(double r) {
		if (r <= 0) {
			throw new IllegalArgumentException("Такого круга не существует");
		}
		this.r = r;
	}
	
	
	
	public double diametr(){
		return 2 * r;
	}
	
	public double dlina_around() {
		return 2 * Math.PI * r;
	}
	
	public double area() {
		return Math.PI * r * r;
	}
	
	
}
