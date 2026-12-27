package ru.oivt.rectanglecli.ui;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Rectangle;
import ru.oivt.rectanglecli.util.InputUtils;
import ru.oivt.rectanglecli.util.ConsoleUtils;

public class RectangleMenu {
	
	
	public static void show(Scanner sc) {
		
		Rectangle rect;
		double a,b;
		
		while (true) {

			ConsoleUtils.printHeader("ПРЯМОУГОЛЬНИК");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр прямоугольника ");
    		System.out.println("2. Площадь прямоугольника ");
    		System.out.println("3. Диагональ прямоугольника ");
    		System.out.println("4. Радиус описанной окружности ");
    		System.out.println("5. Длина описанной окружности ");
    		String choise_Rect  = sc.nextLine();
    		
    		if (choise_Rect.equals("0")) {
    			return;
    		}
    		
    		
    		else if(!(choise_Rect.equals("1") || choise_Rect.equals("2") || choise_Rect.equals("3") || 
    				choise_Rect.equals("4") || choise_Rect.equals("5"))) {
    			System.out.println("Такой команды нету");
    			continue;
    		}
    		
    		
    		try {
    			a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
    			b = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
    			rect = new Rectangle(a,b);
    		} catch(NumberFormatException e) {
    			ConsoleUtils.printError("Цифры != строкам");
    			continue;
    		} catch(IllegalArgumentException e ){
    			ConsoleUtils.printError(e.getMessage());
    			System.out.println("Правила построения прямоугольника:\n1. Стороны не могут быть отрицательными или равными 0\n2. A > 0, B > 0");
    			continue;
    		}
    		
    		
    		switch(choise_Rect) {
    		
    		
	    		case "1":
	    			ConsoleUtils.printResult("Периметр прямоугольника: ", rect.perimeter());
	    			break;
	    			
	    		case "2":
	    			System.out.println("Площадь прямоугольника: " + rect.area());
	    			ConsoleUtils.printResult("округленная площадь прямоугольника: ", rect.area());
	    			break;
	    			
	    		case "3":
	    			ConsoleUtils.printResult("Диагональ прямоугольника: ", rect.diagonal());
	    			break;
	    		
	    		case "4":
	    			ConsoleUtils.printResult("Радиус описанной окружности: ", rect.circumradius());
	    			break;
	    		
	    		case "5":
	    			ConsoleUtils.printResult("Длина описанной окружности: ", rect.dlina_circumradius());
	    			break;
	    			
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        	
    		}
    	ConsoleUtils.pause(sc);
		}
			
	}
}
