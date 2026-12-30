import java.util.Arrays;
import java.util.Scanner;

public class GrahamsScan {
    static class Point {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static int orientation(Point p, Point q, Point r) {
        int val = (q.y - p.y) * (r.x - q.x) - (q.x - p.x) * (r.y - q.y);
        if (val == 0) {
            return 0; // collinear
        }
        return (val > 0) ? 1 : 2; // clockwise or counterclockwise
    }

    static int distSq(Point p1, Point p2) {
        return (p1.x - p2.x) * (p1.x - p2.x) + (p1.y - p2.y) * (p1.y - p2.y);
    }

    static int bottomMost(Point[] points, int n) {
        int minIdx = 0;
        for (int i = 1; i < n; i++) {
            if (points[i].y < points[minIdx].y
                    || (points[i].y == points[minIdx].y && points[i].x < points[minIdx].x)) {
                minIdx = i;
            }
        }
        return minIdx;
    }

    static void convexHull(Point[] points, int n) {
        if (n < 3) {
            System.out.println("Convex hull not possible");
            return;
        }

        int minIdx = bottomMost(points, n);
        Point temp = points[0];
        points[0] = points[minIdx];
        points[minIdx] = temp;

        Point pivot = points[0];
        Arrays.sort(points, 1, n, (a, b) -> {
            int o = orientation(pivot, a, b);
            if (o == 0) {
                return Integer.compare(distSq(pivot, a), distSq(pivot, b));
            }
            return (o == 2) ? -1 : 1;
        });

        Point[] hull = new Point[n];
        int top = 0;
        hull[top++] = points[0];
        hull[top++] = points[1];

        for (int i = 2; i < n; i++) {
            while (top > 1 && orientation(hull[top - 2], hull[top - 1], points[i]) != 2) {
                top--;
            }
            hull[top++] = points[i];
        }

        System.out.print("Convex Hull: ");
        for (int i = 0; i < top; i++) {
            System.out.print("(" + hull[i].x + ", " + hull[i].y + ") ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of points: ");
        int n = scanner.nextInt();
        if (n <= 0 || n > 100) {
            System.out.println("Invalid number of points");
            scanner.close();
            return;
        }

        Point[] points = new Point[n];
        System.out.println("Enter the points (x y):");
        for (int i = 0; i < n; i++) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            points[i] = new Point(x, y);
        }

        convexHull(points, n);
        scanner.close();
    }
}
