public abstract class Shape {
    protected Point centerPoint;
    private static int count = 0;

    public Shape() {
    }

    public Shape(Point centerPoint) {
        this.centerPoint = centerPoint;
        count++;
    }

    public Point getCenterPoint() {
        return this.centerPoint;
    }

    public static int getCount() {
        return count;
    }

    public void setCenterPoint(Point centerPoint) {
        this.centerPoint = centerPoint;
    }

    @Override
    public String toString() {
        return "CenterPoint" + centerPoint;
    }
}
