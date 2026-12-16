package ru.oivt.rectanglecli.model;

public class Qvadrat {
	
	private double a;
	
	public Qvadrat(double a) {
		if (a <= 0) {
			throw new  IllegalArgumentException("Такой квадрат не существует ");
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
	
	public double circumradius() {
		return diagonal()/2;
	}
	
	public double in_radius() {
		return a/2;
	}
	
	public double dlina_circumradius() {
		return 2 * Math.PI * circumradius();
	}
	
	public double dlina_in_radius() {
		return 2 * Math.PI * in_radius();
	}
}
