package ru.oivt.rectanglecli.ui;
import java.util.Scanner;


public class MainMenu {
	
	public static void show(Scanner sc) {
		
		while  (true) {
	    	System.out.println("*********Rectanglee - cli ***********");
	    	System.out.println("Меню выбора фигуры: \n");
	    	System.out.println("1. Прямоугольник");
	    	System.out.println("2. Треугольник");
	    	System.out.println("3. Квадрат");
	    	System.out.println("4. Круг");
	    	System.out.println("5. Равнобедренная трапеция");
	    	System.out.println("0. Выход");
	    	
	    	String choise = sc.nextLine();
	    	
	    	switch(choise) {
    		
    			case "0":
    			    return;
    			
    			case "1":
    				RectangleMenu.show(sc);
    				break;
    			case "2":
    				TryangleMenu.show(sc);
    				break;
    				
    			case "3":
    				QvadratMenu.show(sc);
    				break;
    				
    			case "4":
    				CircleMenu.show(sc);
    				break;
    				
    			case "5":
    				TrapezoidMenu.show(sc);
    				break;
    				
    			default:
    				System.out.println("Такой команды нет");
	    
    			    
    		}    	
		}
	}

}
