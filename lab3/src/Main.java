// інтерфейс спільний
interface Shape {
    int getArea();
}

// Клас Rectangle
class Rectangle implements Shape {
    private int width;
    private int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public int getArea() {
        return width * height;
    }
}

// Клас Square
class Square implements Shape {
    private int side;

    public Square(int side) {
        this.side = side;
    }

    @Override
    public int getArea() {
        return side * side;
    }
}

// тест клас
public class Main {
    public static void main(String[] args) {
        Shape rect = new Rectangle(5, 10);
        Shape square = new Square(10);

        System.out.println("Rectangle area: " + rect.getArea());
        System.out.println("Square area: " + square.getArea());
    }
}
