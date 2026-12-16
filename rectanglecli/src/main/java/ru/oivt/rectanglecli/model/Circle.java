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
	
	public double sideA_qvad_in_radius() {
		return r * Math.sqrt(2) ;
	}
	
	public double perim_qvad_in_radius() {
		return 4 * r * Math.sqrt(2);
	}
	
	public double area_qvad_in_radius() {
		return  2 * r * r; 
	}
	
	public double sideA_qvad_circumradius() {
		return 2 * r;
	}
	
	public double perim_qvad_circumradius() {
		return 8 * r;
	}
	
	public double area_qvad_circumradius() {
	return 4 * r * r;
	}
	
	
	
}
