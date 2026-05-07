package Algorithm;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import Points.Point;

public class Chan {
    private long iterationCounter;

    public Chan(){
        this.iterationCounter = 0;
    }

    public void reset(){
        this.iterationCounter = 0;
    }

    public long getIterationCounter(){
        return iterationCounter;
    }

    public List<Point> convexHull(Point[] points) {
        List<Point> list = new ArrayList<>();
        for (Point p : points) list.add(p);
        return convexHull(list);
    }

    public List<Point> convexHull(List<Point> points) {
        if (points.size() <= 1) return new ArrayList<>(points);

        List<Point> unique = new ArrayList<>();
        for (Point p : points) {
            boolean found = false;
            for (Point q : unique) {
                if (q.x == p.x && q.y == p.y) {
                    found = true;
                    break;
                }
            }
            if (!found) unique.add(p);
        }

        if (unique.size() <= 2) return new ArrayList<>(unique);

        return grahamScan(unique);
    }

    private List<Point> grahamScan(List<Point> points) {
        Point lowest = points.get(0);
        for (Point p : points) {
            if (p.y < lowest.y || (p.y == lowest.y && p.x < lowest.x)) {
                lowest = p;
            }
        }

        final Point finalLowest = lowest;

        List<Point> sorted = new ArrayList<>(points);
        sorted.sort((a, b) -> {
            if (a == finalLowest) return -1;
            if (b == finalLowest) return 1;

            long orient = Point.orientation(finalLowest, a, b);

            if (orient > 0) {
                return -1;
            } else if (orient < 0) {
                return 1;
            } else {
                long distA = Point.dist(finalLowest, a);
                long distB = Point.dist(finalLowest, b);
                return Long.compare(distA, distB);
            }
        });

        Stack<Point> stack = new Stack<>();
        stack.push(sorted.get(0));
        stack.push(sorted.get(1));

        for (int i = 2; i < sorted.size(); i++) {
            Point top = stack.pop();
            Point second = stack.peek();
            Point current = sorted.get(i);

            while (Point.orientation(second, top, current) <= 0 && stack.size() >= 2) {
                top = stack.pop();
                second = stack.peek();
            }

            stack.push(top);
            stack.push(current);
            iterationCounter++;
        }

        return new ArrayList<>(stack);
    }
}
