package ru.oivt.rectanglecli.model;

public class Rectangle {
	
	
	
	
	private double a;
	private double b;
	
	public Rectangle(double a, double b) {
		
		if (a < 0 || b < 0 ) {
			throw new IllegalArgumentException("Отрицательные стороны, гениально");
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
		

}
