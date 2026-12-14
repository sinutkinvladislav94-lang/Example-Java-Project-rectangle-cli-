package ru.oivt.rectanglecli.model;

public class Qvadrat {
	
	private double a;
	
	public Qvadrat(double a) {
		if (a <= 0) {
			throw new  IllegalArgumentException("Такого квадрата не может существовать");
		} 
		this.a = a;
	}

	
	
	public double perimeter() {
		return a * 4;
		
	}
	
	public double area() {
		return a * a;
	}
	
	public double diagonal() {
		double S = area();
		return Math.sqrt(2 * S);
	}	
}
