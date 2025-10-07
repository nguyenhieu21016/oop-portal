public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle() {
    }

    public Rectangle(Point centerPoint, double width, double height) {
        super(centerPoint);
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Rectangle[" + super.toString() +
                ", width=" + width + ", height=" + height + "]";
    }
}
