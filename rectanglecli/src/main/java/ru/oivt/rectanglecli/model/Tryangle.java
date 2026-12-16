package ru.oivt.rectanglecli.model;

public class Tryangle {
	
	private double a;
	private double b;
	private double c;
	
	public Tryangle(double a, double b, double c ) {
		if (a + b < c || a + c < b || c + b < a || a <= 0 || b <= 0 || c <= 0) {
			throw new IllegalArgumentException("Такой треугольник не существует ");
		}
		this.a = a;
		this.b = b;
		this.c = c;
		
	}
	
	
	public double getA(){
		return a;
	}
	
	public double getB() {
		return b;
	}
	
	public double getC() {
		return c;
	}
	
	
	
	public double perimeter() {
		return a + b + c ;
	}
	
	public double area() {
		double p = perimeter()/2;
		return Math.sqrt(p * (p - a) * (p - b) * (p - c));
	}
	
	public double height_sideA() {
		double s = area();
		return (2 * s) / a;
	}
	
	public double height_sideB() {
		double s = area();
		return (2 * s) / b;
	}
	
	public double height_sideC() {
		double s = area();
		return (2 * s) / c;
	}
	
	public double circumradius() {
		return (a*b*c)/ (4 * area());
	}
	
	public double in_radius() {
		return area() / (perimeter() / 2);
	}
	
	public double dlina_circumradius() {
		return 2 * Math.PI * circumradius();
	}
	
	public double dlina_in_radius() {
		return 2 * Math.PI * in_radius();
	}
	
	
	
	
	
}
