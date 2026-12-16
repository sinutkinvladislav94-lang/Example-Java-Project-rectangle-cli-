package ru.oivt.rectanglecli.model;

public class Trapezoid {
	
	private double a;
	private double b;
	private double c;
	
	
	public Trapezoid(double a, double b, double c) {
		if ((a <= 0 || b <=0 || c <= 0) || (a == b) || (c <= (Math.abs(b-a) / 2)) ) {
			throw new IllegalArgumentException("Такой равнобедренной трапеции не существует");
		}
		this.a= a;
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
		return a + b + 2*c;
	}
	
	public double middle_line() {
		return (a + b)/2;
	}
	
	public double height() {
		return Math.sqrt(c*c - (Math.pow((b-a),2) / 4 ));
	}
	
	public double area() {
		double m = middle_line();
		double h = height();
		return m * h;
	}
	
	public double diagonal() {
		return Math.sqrt(a * b + c * c);
	}
	
	public double circumradius() {
		return  (c * diagonal() / (2 * height()) );
	}
	
	public double dlina_circumradius() {
		return 2 * Math.PI * circumradius();
	}
	
	public double area_trapezoid_circumradius() {
		return Math.PI * Math.pow(circumradius(),2);
	}
	
}
