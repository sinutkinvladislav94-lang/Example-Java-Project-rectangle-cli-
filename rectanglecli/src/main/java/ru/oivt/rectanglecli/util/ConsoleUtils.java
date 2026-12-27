package ru.oivt.rectanglecli.util;
import java.util.Scanner;
import java.util.Locale;

public class ConsoleUtils {
	
	public static void printHeader(String title) {
		System.out.println("================================");
		System.out.println(title);		
	}
	
	public static void printResult(String message, double result) {
		System.out.printf(Locale.US, "%s: %.2f%n", message, result);
		
	}
	
	public static void printError(String message) {
		System.out.printf("ОШИБКА \n" +  message + "\n");
	}
	
	public static void pause(Scanner sc) {
		System.out.println("Нажмите Enter для продолжения");
		sc.nextLine();
	}
	
	
}
