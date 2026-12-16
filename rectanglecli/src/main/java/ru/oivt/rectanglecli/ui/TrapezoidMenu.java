package ru.oivt.rectanglecli.ui;
import java.util.Locale;
import java.util.Scanner;
import ru.oivt.rectanglecli.model.Trapezoid;
import ru.oivt.rectanglecli.util.InputUtils;

public class TrapezoidMenu {
	
	public static void show(Scanner sc) {
		
		
		Trapezoid trapez;
		double a, b ,c;
		
		while (true) {
    		System.out.println("*****Равнобедренная трапеция*******");
    		System.out.println("Выберите тип операции из предложенных ниже: ");
    		System.out.println("0. Возврат в основное меню");
    		System.out.println("1. Периметр трапеции ");
    		System.out.println("2. Средняя линия трапеции ");
    		System.out.println("3. Высота трапеции");
    		System.out.println("4. Площадь трапеции");
    		System.out.println("5. Диагональ трапеции");
    		String choise_Trapez  = sc.nextLine();
    		
    		if  (choise_Trapez.equals("0") ) {
    			return;
    		}
    		
    		else if (!(choise_Trapez.equals("1") || choise_Trapez.equals("2") || choise_Trapez.equals("3") || choise_Trapez.equals("4") || choise_Trapez.equals("5"))) {
    			System.out.println("Такой команды нету");
    			continue;
    			
    		}
    		
    			
    		try {
	    		a = InputUtils.readPositiveDouble(sc , "Введите основание А ");
	    		b = InputUtils.readPositiveDouble(sc, "Введите основание Б ");
	    		c = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
    		
	    		trapez = new Trapezoid(a,b,c);
    		
    		} catch (NumberFormatException e) {
    			System.out.println(e.getMessage());
    			System.out.println("Цифры != строкам");
    			continue;
    		}
    		
    		catch(IllegalArgumentException e ){
    			System.out.println(e.getMessage());
    			System.out.println("Правило создание фигуры:\n1.Основания и стороны не могут быть отрицательными или  равны 0\n2.Основание А и Б не должны быть равны друг другу\n3.Боковая сторона должна быть больше C > (|B - A| / 2)");
    			
    		continue;}
    		
    		
    		switch(choise_Trapez) {
    		
    				
	    		case "1":
	    			System.out.printf(Locale.US,"Периметр трапеции: %.2f%n", trapez.perimeter());
	    			System.out.println("\n");
	    			break;
	    			
	    		case "2":
	    			System.out.printf(Locale.US,"Средняя линия трапеции: %.2f%n", trapez.middle_line());
	    			System.out.println("\n");
	    			break;
	    			
	    		case "3":
	    			System.out.printf(Locale.US,"Высота трапеции: %.2f%n", trapez.height());
	    			System.out.println("\n");
	    			break;
	    		
	    		case "4":
	    			System.out.printf(Locale.US,"Площадь трапеции: %.2f%n", trapez.area());
	    			System.out.println("\n");
	    			break;
	    		
	    		case "5":
	    			System.out.printf(Locale.US,"Диагональ трапеции: %.2f%n",trapez.diagonal());
	    			System.out.println("\n");
	    			break;
	    			
	    		
	    		default:
	    			
	        		System.out.println("Такой команды нету\n");
	        		System.out.println("\n");
	        		
    		}
		}
	}

}
