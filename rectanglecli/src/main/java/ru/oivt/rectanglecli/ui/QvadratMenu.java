package ru.oivt.rectanglecli.ui;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Qvadrat;
import ru.oivt.rectanglecli.util.ConsoleUtils;
import ru.oivt.rectanglecli.util.InputUtils;


public class QvadratMenu {
	
	public static void show(Scanner sc) {
		
		Qvadrat Qvad;
		double a;
		
		while (true) {
			ConsoleUtils.printHeader("КВАДРАТ");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр квадрата");
    		System.out.println("2. Площадь квадрата");
    		System.out.println("3. Диагональ квадрата");
    		System.out.println("4. Радиус описанной окружности");
    		System.out.println("5. Длина описанной окружности");
    		System.out.println("6. Радиус вписанной окружности");
    		System.out.println("7. Длина вписанной окружности");
    		String choise_Qvad  = sc.nextLine();
    		
    		if (choise_Qvad.equals("0")) {
    			return;
    		}
    		
    		else if (!(choise_Qvad.equals("1") || choise_Qvad.equals("2") || choise_Qvad.equals("3") || choise_Qvad.equals("4") 
    				|| choise_Qvad.equals("5") || choise_Qvad.equals("6") || choise_Qvad.equals("7")))  {
    			System.out.println("Такой команды нету");
    			continue;
    		}
    		
    		try {
    		a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
    		Qvad = new Qvadrat(a);
    		
    		} catch (NumberFormatException e) {
    			ConsoleUtils.printError("Цифры != строкам");
    			continue;
    			
    		} catch (IllegalArgumentException e ) {
    			ConsoleUtils.printError(e.getMessage());
    			System.out.println("Правила построения квадрата:\n1. Сторона не может быть отрицательной или равной 0\n2. Все четыре стороны должны быть равны\n3. A > 0");
    			continue;
    		}
    		
    		switch(choise_Qvad) {
    		
    				
	    		case "1":
	    			ConsoleUtils.printResult("Периметр: ",Qvad.perimeter());
	    			break;
	    			
	    		case "2":
	    			ConsoleUtils.printResult("Площадь: ",Qvad.area());
	    			break;
	    			
	    		case "3":
	    			ConsoleUtils.printResult("Диагональ: ", Qvad.diagonal());
	    			break;
	    			
	    		case "4":
	    			ConsoleUtils.printResult("Радиус описанной окружности: ", Qvad.circumradius());
	    			break;
	    		
	    		case "5":
	    			ConsoleUtils.printResult("Длина описанной окружности: ", Qvad.dlina_circumradius());
	    			break;
	    			
	    		case "6":
	    			ConsoleUtils.printResult("Радиус вписанной окружности: ", Qvad.in_radius());
	    			break;
	    			
	    		case "7":
	    			ConsoleUtils.printResult("Длина вписанной окружности: ", Qvad.dlina_in_radius());
	    			break;
	    			
	    			
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        		
	        		
    		}
    		ConsoleUtils.pause(sc);
		}
	}

}
