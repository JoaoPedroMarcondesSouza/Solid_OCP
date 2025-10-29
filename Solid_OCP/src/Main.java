package view;

import model.AreaCalculator;
import model.Circle;
import model.Rectangle;
import model.Square;
import model.Triangle;

public class Main {

    public static void main(String[] args) {

        // Criação das formas geométricas
        Rectangle rectangle = new Rectangle(5.0, 10.0);
        Circle circle = new Circle(8.5);
        Square square = new Square(12.0);
        Triangle triangle = new Triangle(5.0, 7.0);

        // Instancia o calculador de áreas
        AreaCalculator calculator = new AreaCalculator();

        // Calcula e armazena as áreas
        calculator.calculateArea(rectangle);
        calculator.calculateArea(circle);
        calculator.calculateArea(square);
        calculator.calculateArea(triangle);

        // Exibe os resultados
        System.out.println("**** ÁREAS CALCULADAS ****");
        for (String shape : calculator.getAreaDescriptions()) {
            System.out.println(shape);
        }
    }
}
