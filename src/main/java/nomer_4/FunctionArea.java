package nomer_4;

public class FunctionArea {
    public static void main(String[] args) {
        // Пример использования: отрезок от 0 до 1
        double a = 0.0;
        double b = 1.0;

        double area = calculateArea(a, b, 1000); // 1000 - количество прямоугольников для аппроксимации

        System.out.printf("Площадь под графиком функции f(x) = x^3 + x + 1 на отрезке [%.2f, %.2f] равна: %.6f\n", a, b, area);
    }

    // Метод для вычисления значения функции
    public static double f(double x) {
        return Math.pow(x, 3) + x + 1;
    }

    // Метод прямоугольников для вычисления площади (интеграла)
    public static double calculateArea(double a, double b, int n) {
        double h = (b - a) / n;  // Шаг разбиения
        double area = 0;

        for (int i = 0; i < n; i++) {
            double x = a + (i + 0.5) * h;  // Середина прямоугольника
            area += f(x) * h;
        }

        return area;
    }

    // Альтернативный метод: метод трапеций (более точный)
    public static double calculateAreaTrapezoid(double a, double b, int n) {
        double h = (b - a) / n;
        double area = (f(a) + f(b)) / 2;

        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            area += f(x);
        }

        return area * h;
    }
}