package nomer_4;

public class FunctionRoot {
    public static void main(String[] args) {
        double root = findRoot(-10, 10, 0.0001);
        System.out.printf("Корень функции f(x) = x^3 + x + 1 равен: %.6f\n", root);
        System.out.printf("Проверка: f(%.6f) = %.6f\n", root, f(root));
    }

    // Метод для вычисления значения функции
    public static double f(double x) {
        return Math.pow(x, 3) + x + 1;
    }

    // Метод бисекции (деления отрезка пополам)
    public static double findRoot(double a, double b, double epsilon) {
        // Проверяем, что на концах отрезка функция принимает значения разных знаков
        if (f(a) * f(b) > 0) {
            System.out.println("На концах отрезка функция имеет одинаковые знаки. Нельзя применить метод бисекции.");
            return Double.NaN;
        }

        double c = 0;

        while (Math.abs(b - a) > epsilon) {
            c = (a + b) / 2;

            if (f(a) * f(c) < 0) {
                b = c;
            } else {
                a = c;
            }
        }

        return c;
    }

    // Альтернативный метод: метод Ньютона (метод касательных)
    public static double findRootNewton(double x0, double epsilon) {
        double x = x0;
        double delta;

        do {
            // f(x) = x^3 + x + 1
            // f'(x) = 3x^2 + 1
            double fx = f(x);
            double dfx = 3 * Math.pow(x, 2) + 1;

            if (Math.abs(dfx) < 1e-15) {
                System.out.println("Производная близка к нулю. Метод Ньютона не сходится.");
                return Double.NaN;
            }

            delta = fx / dfx;
            x = x - delta;

        } while (Math.abs(delta) > epsilon);

        return x;
    }
}