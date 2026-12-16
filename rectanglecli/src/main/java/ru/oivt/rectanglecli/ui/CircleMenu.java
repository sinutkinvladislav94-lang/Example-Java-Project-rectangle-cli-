package ru.oivt.rectanglecli.ui;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Circle;
import ru.oivt.rectanglecli.util.InputUtils;
import ru.oivt.rectanglecli.util.ConsoleUtils;

public class CircleMenu {
	
	public static void show(Scanner sc) {
		
		Circle circle;
		double r;
		
		
		while (true) {
			ConsoleUtils.printHeader("КРУГ");;
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Диаметр круга");
    		System.out.println("2. Длина круга");
    		System.out.println("3. Площадь круга");
    		System.out.println("4. Сторона вписанного квадрата");
    		System.out.println("5. Периметр вписанного квадрата");
    		System.out.println("6. Площадь вписанного квадрата");
    		System.out.println("7. Сторона описанного квадрата");
    		System.out.println("8. Периметр описанного квадрата");
    		System.out.println("9. Площадь описанного квадрата");
    		
    		String choise_Circle  = sc.nextLine();
    		
    		if (choise_Circle.equals("0")) {
    			return;
    		}
    		
    		else if (!(choise_Circle.equals("1") || choise_Circle.equals("2") || choise_Circle.equals("3") || choise_Circle.equals("4") 
    				|| choise_Circle.equals("5") || choise_Circle.equals("6") || choise_Circle.equals("7") || choise_Circle.equals("8") 
    				|| choise_Circle.equals("9")))  {
    			System.out.println("Такой команды нету");
    			continue;
    		}
    		
    		try {
    			
    		r = InputUtils.readPositiveDouble(sc , "Введите радиус окружности ");
    		circle = new Circle(r);
    		
    		} catch(NumberFormatException e) {
    			ConsoleUtils.printError("Цифры != строкам");
    			continue;
    			
    		} catch(IllegalArgumentException e) {
    			ConsoleUtils.printError(e.getMessage());
    			System.out.println("Правила построения круга:\n1. Радиус не может быть отрицательным или равным 0\n2. R > 0");
    			continue;
    		}
    		
    		switch(choise_Circle) {	
    				
	    		case "1":
	    			ConsoleUtils.printResult("Диаметр круга: ",circle.diametr());
	    			break;
	    			
	    		case "2":
	    			ConsoleUtils.printResult("Длина круга: ", circle.dlina_around());
	    			break;
	    			
	    		case "3":
	    			ConsoleUtils.printResult("Площадь круга: ",circle.area());
	    			break;
	    		
	    		case "4":
	    			ConsoleUtils.printResult("Сторона вписанного квадрата: ",circle.sideA_qvad_in_radius());
	    			break;
	    		
	    		case "5":
	    			ConsoleUtils.printResult("Периметр вписанного квадрата: ",circle.perim_qvad_in_radius());
	    			break;
	    			
	    		case "6":
	    			ConsoleUtils.printResult("Площадь вписанного квадрата: ",circle.area_qvad_in_radius());
	    			break;	    		
	    			
	    		case "7":
	    			ConsoleUtils.printResult("Сторона описанного квадрата: ",circle.sideA_qvad_circumradius());
	    			break;
	    		
	    		case "8":
	    			ConsoleUtils.printResult("Периметр описанного квадрата: ",circle.perim_qvad_circumradius());
	    			break;
	    			
	    		case "9":
	    			ConsoleUtils.printResult("Площадь описанного квадрата: ",circle.area_qvad_circumradius());
	    			break;

	    			
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        		
	        		
    		}
    	ConsoleUtils.pause(sc);
    	}	
			
	}

}
