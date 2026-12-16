package ru.oivt.rectanglecli.model;

public class Rectangle {
	
	
	
	
	private double a;
	private double b;
	
	public Rectangle(double a, double b) {
		
		if (a <= 0 || b <= 0 ) {
			throw new IllegalArgumentException("Такого прямоугольника не существует");
		}
		
		this.a = a;
		this.b = b;
	} 
	
	
	
	public double getA() {
		return a;
	}
	
	public double getB() {
		return b;
	}
	
	public double perimeter() {
		return (a + b) *2;
	}
	
	public double area() {
		return a * b;
	}
	
	
	public double diagonal() {
		return Math.sqrt(a * a + b * b);
	}
	
	public double circumradius() {
		return diagonal()/2;
	}
	
	
	public double dlina_circumradius() {
		return Math.PI * diagonal();
	}
	
	
	

	
}
