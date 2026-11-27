package Task2;

import Task1.Point;

public class Line {
    private Point p1;
    private Point p2;

    public Line() {
        this.p1 = new Point(0, 0);
        this.p2 = new Point(0, 0);
    }

    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public Point getP1() {
        return p1;
    }

    public void setP1(Point p1) {
        this.p1 = p1;
    }

    public Point getP2() {
        return p2;
    }

    public void setP2(Point p2) {
        this.p2 = p2;
    }

    @Override
    public String toString() {
        return "Line from " + p1 + " to " + p2;
    }

    public double getLength() {
        return p1.distance(p2);
    }

    public static void main(String[] args) {
        Line line1 = new Line();
        System.out.println("line1 = " + line1);
        System.out.println("Length of line1: " + line1.getLength());

        Point p1 = new Point(3, 4);
        Point p2 = new Point(6, 8);
        Line line2 = new Line(p1, p2);
        System.out.println("line2 = " + line2);
        System.out.println("Length of line2: " + line2.getLength());

        line2.setP1(new Point(0, 0));
        line2.setP2(new Point(3, 4));
        System.out.println("After setters: " + line2);
        System.out.println("Length: " + line2.getLength());
        System.out.println("getP1() = " + line2.getP1());
        System.out.println("getP2() = " + line2.getP2());
    }
}