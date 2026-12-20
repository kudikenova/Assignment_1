package models;
import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private final ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        int n = points.size();
        if (n<2) {
            return 0.0;
        }
        double perimeter = 0.0;
        for (int i = 0; i < n; i++) {
            Point current = points.get(i);
            Point next = points.get((i+1)%n);
            perimeter += current.distance(next);
        }
        return perimeter;
    }

    // getAverageSide()
    public double getAverageSide() {
        int n = points.size();
        if (n<2) {
            return 0.0;
        }
        return calculatePerimeter()/n;
    }

    // getLongestSide()
    public double getLongestSide() {
        int n = points.size();
        if (n<2) {
            return 0.0;
        }
        double maxSide = 0.0;
        for (int i = 0; i < n; i++) {
            double side = points.get(i).distance(points.get((i+1)%n));
            if (side > maxSide) {
                maxSide = side;
            }
        }
        return maxSide;
    }
    public double getLongest() {
        return getLongestSide();
    }
}
