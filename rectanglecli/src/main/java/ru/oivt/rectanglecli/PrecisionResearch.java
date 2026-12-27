package ru.oivt.rectanglecli;

import ru.oivt.rectanglecli.model.Rectangle;

public class PrecisionResearch {

    public static void main(String[] args) {

        research(12, 3.5);
        research(12, 0.25);
        research(3.5, 0.25);
        
        floatingPointResearch();
    }

    public static void research(double a, double b) {

        Rectangle rectangle = new Rectangle(a, b);

        System.out.println("a = " + a + "; b = " + b);
        System.out.println("Периметр: " + rectangle.perimeter());
        System.out.println("Площадь: " + rectangle.area());
        System.out.println("Диагональ: " + rectangle.diagonal());
        System.out.println("Длина окружности: "
                + rectangle.dlina_circumradius());

        System.out.println();
        
    }
    public static void floatingPointResearch() {

        double a = 0.1;
        double b = 0.2;
        double result = a + b;

        System.out.println("0.1 + 0.2 = " + result);
        System.out.println("0.3 = " + 0.3);
        System.out.println("Равенство: " + (result == 0.3));
        System.out.println("Погрешность: "
                + Math.abs(result - 0.3));
        System.out.println("Сравнение с допуском: "
                + (Math.abs(result - 0.3) < 1e-9));
    }
}