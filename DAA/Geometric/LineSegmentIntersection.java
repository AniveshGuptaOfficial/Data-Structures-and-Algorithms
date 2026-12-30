public class LineSegmentIntersection {
    static class Point {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static boolean onSegment(Point p, Point q, Point r) {
        return q.x <= Math.max(p.x, r.x) && q.x >= Math.min(p.x, r.x)
                && q.y <= Math.max(p.y, r.y) && q.y >= Math.min(p.y, r.y);
    }

    // 0 -> collinear, 1 -> clockwise, 2 -> counterclockwise
    static int orientation(Point p, Point q, Point r) {
        long val = (long) (q.y - p.y) * (r.x - q.x) - (long) (q.x - p.x) * (r.y - q.y);
        if (val == 0) {
            return 0;
        }
        return (val > 0) ? 1 : 2;
    }

    static boolean doIntersect(Point p1, Point q1, Point p2, Point q2) {
        int o1 = orientation(p1, q1, p2);
        int o2 = orientation(p1, q1, q2);
        int o3 = orientation(p2, q2, p1);
        int o4 = orientation(p2, q2, q1);

        // General case
        if (o1 != o2 && o3 != o4) {
            return true;
        }

        // Special collinear cases
        if (o1 == 0 && onSegment(p1, p2, q1)) {
            return true;
        }
        if (o2 == 0 && onSegment(p1, q2, q1)) {
            return true;
        }
        if (o3 == 0 && onSegment(p2, p1, q2)) {
            return true;
        }
        if (o4 == 0 && onSegment(p2, q1, q2)) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        Point p1 = new Point(1, 1);
        Point q1 = new Point(10, 1);
        Point p2 = new Point(1, 2);
        Point q2 = new Point(10, 2);
        System.out.println("Parallel segments intersect? " + doIntersect(p1, q1, p2, q2));

        Point p3 = new Point(10, 0);
        Point q3 = new Point(0, 10);
        Point p4 = new Point(0, 0);
        Point q4 = new Point(10, 10);
        System.out.println("Crossing segments intersect? " + doIntersect(p3, q3, p4, q4));

        Point p5 = new Point(-5, -5);
        Point q5 = new Point(0, 0);
        Point p6 = new Point(1, 1);
        Point q6 = new Point(10, 10);
        System.out.println("Collinear disjoint segments intersect? " + doIntersect(p5, q5, p6, q6));
    }
}
