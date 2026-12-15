package ru.oivt.rectanglecli.ui;
import java.util.Locale;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Tryangle;
import ru.oivt.rectanglecli.util.InputUtils;


public class TryangleMenu {
	
	public static void show(Scanner sc) {
		
		double a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
		double b = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
		double c = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
		Tryangle tryangl = new Tryangle(a,b,c);
		
		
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
    		switch(choise_Tryan) {
    		
    			case "0":
    			    return;
    				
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
