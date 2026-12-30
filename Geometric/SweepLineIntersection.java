import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class SweepLineIntersection {
    static class Point {
        double x;
        double y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    static class Segment {
        int id;
        Point left;
        Point right;

        Segment(int id, Point a, Point b) {
            this.id = id;
            if (a.x < b.x || (a.x == b.x && a.y <= b.y)) {
                this.left = a;
                this.right = b;
            } else {
                this.left = b;
                this.right = a;
            }
        }

        double yAt(double x) {
            if (right.x == left.x) {
                return left.y;
            }
            return left.y + (right.y - left.y) * (x - left.x) / (right.x - left.x);
        }
    }

    static class Event {
        double x;
        double y;
        boolean isLeft;
        Segment segment;

        Event(double x, double y, boolean isLeft, Segment segment) {
            this.x = x;
            this.y = y;
            this.isLeft = isLeft;
            this.segment = segment;
        }
    }

    static int orientation(Point p, Point q, Point r) {
        double val = (q.y - p.y) * (r.x - q.x) - (q.x - p.x) * (r.y - q.y);
        if (Math.abs(val) < 1e-9) {
            return 0;
        }
        return (val > 0) ? 1 : 2;
    }

    static boolean onSegment(Point p, Point q, Point r) {
        return q.x <= Math.max(p.x, r.x) + 1e-9 && q.x >= Math.min(p.x, r.x) - 1e-9
                && q.y <= Math.max(p.y, r.y) + 1e-9 && q.y >= Math.min(p.y, r.y) - 1e-9;
    }

    static boolean doIntersect(Segment s1, Segment s2) {
        Point p1 = s1.left;
        Point q1 = s1.right;
        Point p2 = s2.left;
        Point q2 = s2.right;

        int o1 = orientation(p1, q1, p2);
        int o2 = orientation(p1, q1, q2);
        int o3 = orientation(p2, q2, p1);
        int o4 = orientation(p2, q2, q1);

        if (o1 != o2 && o3 != o4) {
            return true;
        }
        if (o1 == 0 && onSegment(p1, p2, q1)) {
            return true;
        }
        if (o2 == 0 && onSegment(p1, q2, q1)) {
            return true;
        }
        if (o3 == 0 && onSegment(p2, p1, q2)) {
            return true;
        }
        return o4 == 0 && onSegment(p2, q1, q2);
    }

    static boolean hasAnyIntersection(List<Segment> segments) {
        List<Event> events = new ArrayList<>();
        for (Segment s : segments) {
            events.add(new Event(s.left.x, s.left.y, true, s));
            events.add(new Event(s.right.x, s.right.y, false, s));
        }

        // Left endpoints come before right endpoints when x ties
        events.sort(Comparator.comparingDouble((Event e) -> e.x)
                .thenComparing((Event e) -> !e.isLeft)
                .thenComparingDouble(e -> e.y));

        double[] sweepX = { 0 };
        TreeSet<Segment> active = new TreeSet<>((a, b) -> {
            if (a.id == b.id) {
                return 0;
            }
            int cmp = Double.compare(a.yAt(sweepX[0]), b.yAt(sweepX[0]));
            return (cmp != 0) ? cmp : Integer.compare(a.id, b.id);
        });

        for (Event e : events) {
            sweepX[0] = e.x;
            Segment s = e.segment;
            if (e.isLeft) {
                active.add(s);
                Segment above = active.higher(s);
                Segment below = active.lower(s);
                if (above != null && doIntersect(s, above)) {
                    System.out.println("Intersection found between segment " + s.id + " and segment " + above.id);
                    return true;
                }
                if (below != null && doIntersect(s, below)) {
                    System.out.println("Intersection found between segment " + s.id + " and segment " + below.id);
                    return true;
                }
            } else {
                Segment above = active.higher(s);
                Segment below = active.lower(s);
                active.remove(s);
                if (above != null && below != null && doIntersect(above, below)) {
                    System.out.println("Intersection found between segment " + above.id + " and segment " + below.id);
                    return true;
                }
            }
        }

        System.out.println("No intersections found.");
        return false;
    }

    public static void main(String[] args) {
        List<Segment> segments = List.of(
                new Segment(1, new Point(1, 5), new Point(4, 5)),
                new Segment(2, new Point(2, 5), new Point(10, 1)),
                new Segment(3, new Point(3, 2), new Point(10, 3)),
                new Segment(4, new Point(6, 4), new Point(9, 4))
        );

        hasAnyIntersection(segments);
    }
}
