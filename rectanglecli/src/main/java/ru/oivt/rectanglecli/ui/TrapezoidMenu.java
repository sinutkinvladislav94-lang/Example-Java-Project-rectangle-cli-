package ru.oivt.rectanglecli.ui;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Trapezoid;
import ru.oivt.rectanglecli.util.ConsoleUtils;
import ru.oivt.rectanglecli.util.InputUtils;

public class TrapezoidMenu {
	
	public static void show(Scanner sc) {
		
		
		Trapezoid trapez;
		double a, b ,c;
		
		while (true) {
			ConsoleUtils.printHeader("РАВНОБЕДРЕННАЯ_ТРАПЕЦИЯ");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр трапеции ");
    		System.out.println("2. Средняя линия трапеции ");
    		System.out.println("3. Высота трапеции");
    		System.out.println("4. Площадь трапеции");
    		System.out.println("5. Диагональ трапеции");
    		System.out.println("6. Радиус описанной окружности");
    		System.out.println("7. Длина описанной окружности");
    		System.out.println("8. Площадь описанного круга");
    		String choise_Trapez  = sc.nextLine();
    		
    		if  (choise_Trapez.equals("0") ) {
    			return;
    		}
    		
    		else if (!(choise_Trapez.equals("1") || choise_Trapez.equals("2") || choise_Trapez.equals("3") || choise_Trapez.equals("4") || choise_Trapez.equals("5")
    				|| choise_Trapez.equals("6") || choise_Trapez.equals("7") || choise_Trapez.equals("8"))) {
    			System.out.println("Такой команды нету");
    			continue;
    			
    		}
    		
    			
    		try {
	    		a = InputUtils.readPositiveDouble(sc , "Введите основание А ");
	    		b = InputUtils.readPositiveDouble(sc, "Введите основание Б ");
	    		c = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
    		
	    		trapez = new Trapezoid(a,b,c);
    		
    		} catch (NumberFormatException e) {
    			ConsoleUtils.printError("Цифры != строкам");
    			continue;
    		}
    		
    		catch(IllegalArgumentException e ){
    			ConsoleUtils.printError(e.getMessage());
    			System.out.println("Правило создание фигуры:\n1.Основания и стороны не могут быть отрицательными или  равны 0\n2.Основание А и Б не должны быть равны друг другу\n3.Боковая сторона должна быть больше C > (|B - A| / 2)");
    			
    		continue;}
    		
    		
    		switch(choise_Trapez) {
    		
    				
	    		case "1":
	    			ConsoleUtils.printResult("Периметр трапеции: ", trapez.perimeter());
	    			break;
	    			
	    		case "2":
	    			ConsoleUtils.printResult("Средняя линия трапеции: ", trapez.middle_line());
	    			break;
	    			
	    		case "3":
	    			ConsoleUtils.printResult("Высота трапеции: ", trapez.height());
	    			break;
	    		
	    		case "4":
	    			ConsoleUtils.printResult("Площадь трапеции: ", trapez.area());
	    			break;
	    		
	    		case "5":
	    			ConsoleUtils.printResult("Диагональ трапеции: ",trapez.diagonal());
	    			break;
	    		
	    		case "6":
	    			ConsoleUtils.printResult("Радиус описанной окружности: ",trapez.circumradius());
	    			break;
	    			
	    		case "7":
	    			ConsoleUtils.printResult("Длина описанной окружности: ",trapez.dlina_circumradius());
	    			break;	
	    			
	    		case "8":
	    			ConsoleUtils.printResult("Длина описанной окружности: ",trapez.area_trapezoid_circumradius());
	    			break;
	    		
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        		
    		}
    	ConsoleUtils.pause(sc);
		}
	}

}
