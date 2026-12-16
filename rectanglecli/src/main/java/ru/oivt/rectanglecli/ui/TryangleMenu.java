package ru.oivt.rectanglecli.ui;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Tryangle;
import ru.oivt.rectanglecli.util.ConsoleUtils;
import ru.oivt.rectanglecli.util.InputUtils;


public class TryangleMenu {
	
	public static void show(Scanner sc) {
		
		Tryangle tryangl;
		double a,b,c;
		
		while (true) {
			ConsoleUtils.printHeader("ТРЕУГОЛЬНИК");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр треугольника ");
    		System.out.println("2. Площадь треугольника ");
    		System.out.println("3. Высота треугольника относительно стороны А ");
    		System.out.println("4. Высота треугольника относительно стороны Б ");
    		System.out.println("5. Высота треугольника относительно стороны С ");
    		System.out.println("6. Радиус описанной окружности ");
    		System.out.println("7. Длина описанной окружности ");
    		System.out.println("8. Радиус вписанной окружности ");
    		System.out.println("9. Длина вписанной окружности ");
    		
    		String choise_Tryan  = sc.nextLine();
    		
    		if (choise_Tryan.equals("0") ) {
    			return;
    		}
    		else if (!(choise_Tryan.equals("1") ||choise_Tryan.equals("2") ||choise_Tryan.equals("3") || choise_Tryan.equals("4") || choise_Tryan.equals("5") 
    				|| choise_Tryan.equals("6") ||choise_Tryan.equals("7") ||choise_Tryan.equals("8") ||choise_Tryan.equals("9"))) {
    			System.out.println("Такой команды нету");
    			continue;
    			
    		}
    			
    		try {
    			a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
    			b = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
    			c = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
    			tryangl = new Tryangle(a,b,c);
    		
    		} catch (NumberFormatException e) {
    			ConsoleUtils.printError("Цифры != строкам");
    			continue;
    		}
    		
    		catch(IllegalArgumentException e ){
    			ConsoleUtils.printError(e.getMessage());
    			System.out.println("Правила построения треугольника:\n1. Стороны не могут быть отрицательными или равными 0\n"
    					+ "2. Сумма любых двух сторон должна быть строго больше третьей стороны\n3. A + B > C, A + C > B, B + C > A");
    			continue;
    		}
    			
    		
    		switch(choise_Tryan) {
    		
    				
	    		case "1":
	    			ConsoleUtils.printResult("Периметр: ", tryangl.perimeter());
	    			break;
	    			
	    		case "2":
	    			ConsoleUtils.printResult("Площадь: ",tryangl.area());
	    			break;
	    			
	    		case "3":
	    			ConsoleUtils.printResult("Высота стороны А: ", tryangl.height_sideA());
	    			break;
	    		
	    		case "4":
	    			
	    			ConsoleUtils.printResult("Высота стороны Б: ", tryangl.height_sideB());
	    			break;
	    		
	    		case "5":
	    			ConsoleUtils.printResult("Высота стороны С: ",tryangl.height_sideC());
	    			break;
	    		
	    		case "6":
	    			ConsoleUtils.printResult("Радиус описанной окружности: ",tryangl.circumradius());
	    			break;
	    		
	    		case "7":
	    			ConsoleUtils.printResult("Длина описанной окружности: ",tryangl.dlina_circumradius());
	    			break;
	    		
	    		case "8":
	    			ConsoleUtils.printResult("Радиус вписанной окружности: ",tryangl.in_radius());
	    			break;	
	    		
	    		case "9":
	    			ConsoleUtils.printResult("Длина вписанной окружности: ",tryangl.dlina_in_radius());
	    			break;
	    			
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        	
	        		
    			}
    		ConsoleUtils.pause(sc);
    		}
		}
}
