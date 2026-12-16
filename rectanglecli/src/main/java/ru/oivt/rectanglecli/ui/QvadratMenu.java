package ru.oivt.rectanglecli.ui;
import java.util.Locale;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Qvadrat;
import ru.oivt.rectanglecli.util.InputUtils;

public class QvadratMenu {
	
	public static void show(Scanner sc) {
		
		Qvadrat Qvad;
		double a;
		
		while (true) {
    		System.out.println("*********Квадрат*********");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр квадрата");
    		System.out.println("2. Площадь квадрата");
    		System.out.println("3. Диагональ квадрата");
    		String choise_Qvad  = sc.nextLine();
    		
    		if (choise_Qvad.equals("0")) {
    			return;
    		}
    		
    		else if (!(choise_Qvad.equals("1")) || choise_Qvad.equals("2") || choise_Qvad.equals("3")) {
    			System.out.println("Такой команды нету");
    			continue;
    		}
    		
    		try {
    		a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
    		Qvad = new Qvadrat(a);
    		
    		} catch (NumberFormatException e) {
    			System.out.println(e.getMessage());
    			System.out.println("Цифры != строкам");
    			continue;
    			
    		} catch (IllegalArgumentException e ) {
    			System.out.println(e.getMessage());
    			System.out.println("Правила построения квадрата:\n1. Сторона не может быть отрицательной или равной 0\n2. Все четыре стороны должны быть равны\n3. A > 0");
    			continue;
    		}
    		
    		switch(choise_Qvad) {
    		
    				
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
