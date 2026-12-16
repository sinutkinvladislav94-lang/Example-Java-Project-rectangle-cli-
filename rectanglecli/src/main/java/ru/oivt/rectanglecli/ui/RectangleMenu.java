package ru.oivt.rectanglecli.ui;
import java.util.Locale;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Rectangle;
import ru.oivt.rectanglecli.util.InputUtils;


public class RectangleMenu {
	
	
	public static void show(Scanner sc) {
		
		Rectangle rect;
		double a,b;
		
		while (true) {

    		System.out.println("*******Прямоугольник*********");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр прямоугольника ");
    		System.out.println("2. Площадь прямоугольника ");
    		System.out.println("3. Диагональ прямоугольника ");
    		String choise_Rect  = sc.nextLine();
    		
    		if (choise_Rect.equals("0")) {
    			return;
    		}
    		
    		
    		else if(!(choise_Rect.equals("1") || choise_Rect.equals("2") || choise_Rect.equals("3"))) {
    			System.out.println("Такой команды нету");
    			continue;
    		}
    		
    		
    		try {
    			a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
    			b = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
    			rect = new Rectangle(a,b);
    		} catch(NumberFormatException e) {
    			System.out.println(e.getMessage());
    			System.out.println("Цифры != строкам");
    			continue;
    		} catch(IllegalArgumentException e ){
    			System.out.println(e.getMessage());
    			System.out.println("Правила построения прямоугольника:\n1. Стороны не могут быть отрицательными или равными 0\n2. A > 0, B > 0");
    			continue;
    		}
    		
    		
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
	    		
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        		System.out.println("\n");
	        	
    		}
		}
			
	}
}
