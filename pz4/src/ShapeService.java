public class ShapeService {
    private Shape shape;

    public ShapeService(Shape shape) {
        this.shape = shape;
    }

    public void displayShapeDetails() {
        System.out.println("Площа: " + shape.getArea());
        System.out.println("Периметр: " + shape.getPerimeter());
    }
}
