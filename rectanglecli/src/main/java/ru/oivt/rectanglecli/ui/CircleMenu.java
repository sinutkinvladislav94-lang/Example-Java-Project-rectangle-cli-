package ru.oivt.rectanglecli.ui;
import java.util.Locale;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Circle;
import ru.oivt.rectanglecli.util.InputUtils;


public class CircleMenu {
	
	public static void show(Scanner sc) {
		
		Circle circle;
		double r;
		
		
		while (true) {
    		System.out.println("**********Круг*********");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Диаметр круга");
    		System.out.println("2. Длина круга");
    		System.out.println("3. Площадь круга");
    		String choise_Circle  = sc.nextLine();
    		
    		if (choise_Circle.equals("0")) {
    			return;
    		}
    		
    		else if (!(choise_Circle.equals("1") || choise_Circle.equals("2") || choise_Circle.equals("3"))) {
    			System.out.println("Такой команды нету");
    			continue;
    		}
    		
    		try {
    			
    		r = InputUtils.readPositiveDouble(sc , "Введите радиус окружности ");
    		circle = new Circle(r);
    		
    		} catch(NumberFormatException e) {
    			System.out.println(e.getMessage());
    			System.out.println("Цифры != строкам");
    			continue;
    			
    		} catch(IllegalArgumentException e) {
    			System.out.println(e.getMessage());
    			System.out.println("Правила построения круга:\n1. Радиус не может быть отрицательным или равным 0\n2. R > 0");
    			continue;
    		}
    		
    		switch(choise_Circle) {	
    				
	    		case "1":
	    			System.out.printf(Locale.US,"Диаметр круга: %.2f%n",circle.diametr());
	    			System.out.println("\n");
	    			break;
	    			
	    		case "2":
	    			System.out.printf(Locale.US,"Длина круга: %.2f%n", circle.dlina_around());
	    			System.out.println("\n");
	    			break;
	    			
	    		case "3":
	    			System.out.printf(Locale.US,"Площадь круга: %.2f%n",circle.area());
	    			System.out.println("\n");
	    			break;

	    			
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        		System.out.println("\n");
	        		
	        		
    		}	
    	}	
			
	}

}
