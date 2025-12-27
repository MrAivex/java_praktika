package nomer_2;

public interface Figure {
    double getArea();
    double getPerimeter();
}

// Тогда все классы будут реализовывать этот интерфейс:
// public class Rectangle implements Figure { ... }
// public class Circle implements Figure { ... }
// public class Triangle implements Figure { ... }
