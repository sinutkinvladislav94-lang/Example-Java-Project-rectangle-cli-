package ru.oivt.rectanglecli.util;
import java.util.Scanner;

public class InputUtils {

	public static double readPositiveDouble(Scanner sc, String promt) {
		
		System.out.print(promt);
		String input = sc.nextLine();
		double value = Double.parseDouble(input);
		
		return value;
		
	}

}
