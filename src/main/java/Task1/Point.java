package Task1;

public class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }

    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public String toString() {
        return "[" + x + ";" + y + "]";
    }

    public double distance(Point p) {
        int dx = this.x - p.x;
        int dy = this.y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static void main(String[] args) {
        Point p1 = new Point(5, 3);
        System.out.println("p1 = " + p1);
        System.out.println("Distance from origin: " + p1.distanceFromOrigin());

        p1.translate(2, 1);
        System.out.println("After translate(2,1): " + p1);

        Point p2 = new Point(10, 8);
        System.out.println("p2 = " + p2);
        System.out.println("Distance between p1 and p2: " + p1.distance(p2));

        p1.setLocation(0, 0);
        System.out.println("After setLocation(0,0): " + p1);

        p1.setX(3);
        p1.setY(4);
        System.out.println("After setters: " + p1);
        System.out.println("getX() = " + p1.getX() + ", getY() = " + p1.getY());
        System.out.println("Distance from origin: " + p1.distanceFromOrigin());
    }
}
