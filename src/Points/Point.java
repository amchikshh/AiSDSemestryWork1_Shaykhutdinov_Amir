package Points;

public class Point {
    public long x, y;

    public Point(long x, long y) {
        this.x = x;
        this.y = y;
    }

    public static long orientation(Point a, Point b, Point c){
        return (b.x - a.x) * (c.y - a.y) - (b.y - a.y) * (c.x - a.x);
    }

    public static long dist(Point a, Point b){
        long dx = a.x - b.x;
        long dy = a.y - b.y;
        return dx*dx + dy*dy;
    }
}
