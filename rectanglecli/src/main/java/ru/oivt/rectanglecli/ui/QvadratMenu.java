package ru.oivt.rectanglecli.ui;
import java.util.Locale;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Qvadrat;
import ru.oivt.rectanglecli.util.InputUtils;

public class QvadratMenu {
	
	public static void show(Scanner sc) {
		
		double a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
		Qvadrat Qvad = new Qvadrat(a);
		
		while (true) {
    		System.out.println("*********Квадрат*********");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр квадрата");
    		System.out.println("2. Площадь квадрата");
    		System.out.println("3. Диагональ квадрата");
    		String choise_Qvad  = sc.nextLine();
    		switch(choise_Qvad) {
    		
    			case "0":
    			    return;
    				
	    		case "1":
	    			System.out.printf(Locale.US,"Периметр: %.2f%n",Qvad.perimeter());
	    			System.out.println("\n");
	    			break;
	    			
	    		case "2":
	    			System.out.printf(Locale.US,"Площадь: %.2f%n",Qvad.area());
	    			System.out.println("\n");
	    			break;
	    			
	    		case "3":
	    			System.out.printf(Locale.US,"Диагональ: %.2f%n", Qvad.diagonal());
	    			System.out.println("\n");
	    			break;
	    			
	    		
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        		System.out.println("\n");
	        		
	        		
    		}
    		
		}
	}

}
