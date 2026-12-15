package ru.oivt.rectanglecli;

import ru.oivt.rectanglecli.ui.MainMenu;
import java.util.Scanner;


public class App {
    public static void main(String[] args) {
    	
    	Scanner sc = new Scanner(System.in);
    	
    		MainMenu.show(sc);

	sc.close();
    }
    
}

