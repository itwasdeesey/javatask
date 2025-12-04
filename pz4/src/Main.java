public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);

        ShapeService circleService = new ShapeService(circle);
        ShapeService rectangleService = new ShapeService(rectangle);

        System.out.println("Для кола:");
        circleService.displayShapeDetails();

        System.out.println("\nДля прямокутника:");
        rectangleService.displayShapeDetails();
    }
}
