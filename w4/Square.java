public class Square extends Rectangle {
    public Square() {
    }

    public Square(Point centerPoint, double side) {
        super(centerPoint, side, side);
    }

    @Override
    public String toString() {
        return "Square[" + super.toString();
    }
}
