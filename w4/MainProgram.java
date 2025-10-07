public class MainProgram {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Rectangle(new Point(0, 0), 2, 4),
                new Square(new Point(1, -1), 3),
                new Circle(new Point(1, -2), 4)
        };

        System.out.println(Shape.getCount());
        for (Shape s : shapes) {
            System.out.println(s);
        }

        for (Shape s : shapes) {
            System.out.println(s.getCenterPoint());
        }
    }
}
