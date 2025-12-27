package nomer_2;

public class Main {
    public static void main(String[] args) {
        try {
            // Пример использования прямоугольника
            Rectangle rectangle = new Rectangle(5, 10);
            System.out.println("Rectangle:");
            System.out.println("Area: " + rectangle.getArea());
            System.out.println("Perimeter: " + rectangle.getPerimeter());

            // Пример использования круга
            Circle circle = new Circle(7);
            System.out.println("\nCircle:");
            System.out.println("Area: " + circle.getArea());
            System.out.println("Perimeter: " + circle.getPerimeter());

            // Пример использования треугольника
            Triangle triangle = new Triangle(3, 4, 5);
            System.out.println("\nTriangle:");
            System.out.println("Area: " + triangle.getArea());
            System.out.println("Perimeter: " + triangle.getPerimeter());

            // Пример с некорректными параметрами (будет исключение)
            // Triangle invalidTriangle = new Triangle(1, 2, 10);

        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}