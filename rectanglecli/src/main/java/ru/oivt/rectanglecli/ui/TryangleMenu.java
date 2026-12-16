package ru.oivt.rectanglecli.ui;
import java.util.Locale;
import java.util.Scanner;

import ru.oivt.rectanglecli.model.Trapezoid;
import ru.oivt.rectanglecli.model.Tryangle;
import ru.oivt.rectanglecli.util.InputUtils;


public class TryangleMenu {
	
	public static void show(Scanner sc) {
		
		Tryangle tryangl;
		double a,b,c;
		
		while (true) {
    		System.out.println("*****Треугольник*******");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр треугольника ");
    		System.out.println("2. Площадь треугольника ");
    		System.out.println("3. Высота треугольника относительно стороны А ");
    		System.out.println("4. Высота треугольника относительно стороны Б ");
    		System.out.println("5. Высота треугольника относительно стороны С ");
    		String choise_Tryan  = sc.nextLine();
    		
    		if (choise_Tryan.equals("0") ) {
    			return;
    		}
    		else if (!(choise_Tryan.equals("1") ||choise_Tryan.equals("2") ||choise_Tryan.equals("3") || choise_Tryan.equals("4") || choise_Tryan.equals("5"))) {
    			System.out.println("Такой команды нету");
    			continue;
    			
    		}
    			
    		try {
    			a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
    			b = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
    			c = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
    			tryangl = new Tryangle(a,b,c);
    		
    		} catch (NumberFormatException e) {
    			System.out.println(e.getMessage());
    			System.out.println("Цифры != строкам");
    			continue;
    		}
    		
    		catch(IllegalArgumentException e ){
    			System.out.println(e.getMessage());
    			System.out.println("Правила построения треугольника:\n1. Стороны не могут быть отрицательными или равными 0\n"
    					+ "2. Сумма любых двух сторон должна быть строго больше третьей стороны\n3. A + B > C, A + C > B, B + C > A");
    			continue;
    		}
    			
    		
    		switch(choise_Tryan) {
    		
    				
	    		case "1":
	    			System.out.printf(Locale.US,"Периметр: %.2f%n", tryangl.perimeter());
	    			System.out.println("\n");
	    			break;
	    			
	    		case "2":
	    			System.out.printf(Locale.US,"Площадь: %.2f%n",tryangl.area());
	    			System.out.println("\n");
	    			break;
	    			
	    		case "3":
	    			System.out.printf(Locale.US,"Высота стороны А: %.2f%n", tryangl.height_sideA());
	    			System.out.println("\n");
	    			break;
	    		
	    		case "4":
	    			
	    			System.out.printf(Locale.US,"Высота стороны Б: %.2f%n", tryangl.height_sideB());
	    			System.out.println("\n");
	    			break;
	    		
	    		case "5":
	    			System.out.printf(Locale.US,"Высота стороны С: %.2f%n",tryangl.height_sideC());
	    			System.out.println("\n");
	    			break;
	    			
	    		
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        		System.out.println("\n");
	        	
	        		
    			}
    		}
		}
}
