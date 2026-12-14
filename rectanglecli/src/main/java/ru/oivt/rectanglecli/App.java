package ru.oivt.rectanglecli;
import ru.oivt.rectanglecli.model.Rectangle;
import ru.oivt.rectanglecli.model.Tryangle;
import ru.oivt.rectanglecli.model.Qvadrat;


import java.util.Locale;

import java.util.Scanner;

import ru.oivt.rectanglecli.util.InputUtils;

public class App {
    public static void main(String[] args) {
    	
    	Scanner sc = new Scanner(System.in);
    	
    	while  (true) {
	    	System.out.println("*********Rectanglee - cli ***********");
	    	System.out.println("Меню выбора фигуры: \n");
	    	System.out.println("1. Прямоугольник");
	    	System.out.println("2. Треугольник");
	    	System.out.println("3. Квадрат");
	    	System.out.println("4. Ромб");
	    	System.out.println("5. Многоугольник");
	    	System.out.println("0. Выход");
	    	
	    	String choise = sc.nextLine();
	    	
	    	switch(choise) {
	    	
	    	
	    	case "1":
	    		
	    		while (true) {
		    		System.out.println("Прямоугольник");
		    		System.out.println("Выберите тип операции из предложенных ниже: ");
		    		System.out.println("0. Выход из программы");
		    		System.out.println("1. Периметр прямоугольника ");
		    		System.out.println("2. Площадь прямоугольника ");
		    		System.out.println("3. Диагональ прямоугольника ");
		    		System.out.println("4. Возврат в основное меню");
		    		String choise_Rect  = sc.nextLine();
		    		switch(choise_Rect) {
		    		
		    			case "0":
		    			    sc.close();
		    			    return;
		    				
			    		case "1":
			    			double a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			double b = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
			    			Rectangle rect = new Rectangle(a,b);
			    			double result =  rect.perimeter();
			    			System.out.print(result);
			    			System.out.println("\n");
			    			continue;
			    			
			    		case "2":
			    			double a1 = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			double b1 = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
			    			Rectangle rect1 = new Rectangle(a1,b1);
			    			double result1 =  rect1.area();
			    			System.out.println(result1);
			    			System.out.println("\n");
			    			continue;
			    			
			    		case "3":
			    			double a2 = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			double b2 = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
			    			Rectangle rect2 = new Rectangle(a2,b2);
			    			double result2 =  rect2.diagonal();
			    			System.out.print(result2);
			    			continue;
			    		case "4":
			    			break;
			    		
			    		default:
			    			
			        		System.out.println("Такой команды нету\n");
			        		System.out.println("\n");
			        		continue;
		    		}
		    	break;
	    		}
	    	continue;
	    	
	    	
	    	case "2":
	    		while (true) {
		    		System.out.println("Треугольник");
		    		System.out.println("Выберите тип операции из предложенных ниже: ");
		    		System.out.println("0. Выход из программы");
		    		System.out.println("1. Периметр треугольника ");
		    		System.out.println("2. Площадь треугольника ");
		    		System.out.println("3. Высота треугольника относительно стороны А ");
		    		System.out.println("4. Высота треугольника относительно стороны Б ");
		    		System.out.println("5. Высота треугольника относительно стороны С ");
		    		System.out.println("6. Возврат в основное меню");
		    		String choise_Tryan  = sc.nextLine();
		    		switch(choise_Tryan) {
		    		
		    			case "0":
		    			    sc.close();
		    			    return;
		    				
			    		case "1":
			    			double a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			double b = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
			    			double c = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
			    			Tryangle tryangl = new Tryangle(a,b,c);
			    			double result =  tryangl.perimeter();
			    			System.out.print(result);
			    			System.out.println("\n");
			    			continue;
			    			
			    		case "2":
			    			double a1 = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			double b1 = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
			    			double c1 = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
			    			Tryangle tryangl1 = new Tryangle(a1,b1,c1);
			    			double result1 =  tryangl1.area();
			    			System.out.printf(Locale.US,"Площадь: %.2f%n",result1);
			    			System.out.println("\n");
			    			continue;
			    			
			    		case "3":
			    			double aha = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			double bha = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
			    			double cha = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
			    			Tryangle tryangl2 = new Tryangle(aha,bha,cha);
			    			double result2 =  tryangl2.height_sideA();
			    			System.out.printf(Locale.US,"Высота стороны А: %.2f%n",result2);
			    			continue;
			    		
			    		case "4":
			    			double ahb = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			double bhb = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
			    			double chb = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
			    			Tryangle tryangl3 = new Tryangle(ahb,bhb,chb);
			    			double result3 =  tryangl3.height_sideA();
			    			System.out.printf(Locale.US,"Высота стороны Б: %.2f%n",result3);
			    			continue;
			    		
			    		case "5":
			    			double ahc = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			double bhc = InputUtils.readPositiveDouble(sc, "Введите сторону Б ");
			    			double chc = InputUtils.readPositiveDouble(sc, "Введите сторону С ");
			    			Tryangle tryangl4 = new Tryangle(ahc,bhc,chc);
			    			double result4 =  tryangl4.height_sideA();
			    			System.out.printf(Locale.US,"Высота стороны С: %.2f%n",result4);
			    			continue;
			    			
			    		case "6":
			    			break;
			    		
			    		default:
			    			
			        		System.out.println("Такой команды нету\n");
			        		System.out.println("\n");
			        		continue;
		    		}
		    	break;
	    		}
	    	continue;
	    		
	    	
	    	case "3":
	    		while (true) {
		    		System.out.println("Квадрат");
		    		System.out.println("Выберите тип операции из предложенных ниже: ");
		    		System.out.println("0. Выход из программы");
		    		System.out.println("1. Периметр квадрата");
		    		System.out.println("2. Площадь квадрата");
		    		System.out.println("3. Диагональ квадрата");
		    		System.out.println("4. Возврат в основное меню");
		    		String choise_Qvad  = sc.nextLine();
		    		switch(choise_Qvad) {
		    		
		    			case "0":
		    			    sc.close();
		    			    return;
		    				
			    		case "1":
			    			double a = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			Qvadrat Qvad = new Qvadrat(a);
			    			double result =  Qvad.perimeter();
			    			System.out.printf(Locale.US,"Периметр: %.2f%n",result);
			    			System.out.println("\n");
			    			continue;
			    			
			    		case "2":
			    			double a1 = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			Qvadrat Qvad1 = new Qvadrat(a1);
			    			double result1 =  Qvad1.area();
			    			System.out.printf(Locale.US,"Площадь: %.2f%n",result1);
			    			System.out.println("\n");
			    			continue;
			    			
			    		case "3":
			    			double a2 = InputUtils.readPositiveDouble(sc , "Введите сторону А ");
			    			Qvadrat Qvad2 = new Qvadrat(a2);
			    			double result2 =  Qvad2.diagonal();
			    			System.out.printf(Locale.US,"Диагональ: %.2f%n",result2);
			    			continue;
			    			
			    		case "4":
			    			break;
			    		
			    		default:
			    			
			        		System.out.println("Такой команды нету\n");
			        		System.out.println("\n");
			        		continue;
		    		}
		    	break;
	    		}
	    	continue;
	    		
	    	
	    	case "4":
	    		
	    		
	    		
	    		
	    	case "5":
	    		
	    	case "0": 
	    		break;
	    		
	    		
	    	default:
	    		System.out.println("Такой команды нету");
	    		continue;
	    	} 
	    break;
    	}
	sc.close();
    }
    
}
