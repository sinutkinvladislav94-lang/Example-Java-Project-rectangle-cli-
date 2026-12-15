package ru.oivt.rectanglecli.ui;
import java.util.Locale;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Rectangle;
import ru.oivt.rectanglecli.util.InputUtils;


public class RectangleMenu {
	
	
	public static void show(Scanner sc) {
		
		double a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
		double b = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
		Rectangle rect = new Rectangle(a,b);
		
		while (true) {

    		System.out.println("*******Прямоугольник*********");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр прямоугольника ");
    		System.out.println("2. Площадь прямоугольника ");
    		System.out.println("3. Диагональ прямоугольника ");
    		String choise_Rect  = sc.nextLine();
    		switch(choise_Rect) {
    		
    		
	    		case "1":
	    			System.out.printf(Locale.US,"Периметр прямоугольника: %.2f%n",rect.perimeter());
	    			break;
	    			
	    		case "2":
	    			System.out.printf(Locale.US,"Площадь прямоугольника: %.2f%n",rect.area());
	    			break;
	    			
	    		case "3":
	    			System.out.printf(Locale.US,"Диагональ прямоугольника: %.2f%n",rect.diagonal());
	    			break;
	    			
	    		case "0":
    			    return;
	    		
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        		System.out.println("\n");
	        	
    		}
		}
			
	}
}
