import java.util.Scanner;

public class JarvisMarch {
    static final int MAX_POINTS = 100;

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
            return 0;
        }
        return (val > 0) ? 1 : 2;
    }

    static void convexHull(Point[] points, int n) {
        if (n < 3) {
            System.out.println("Convex hull is not possible");
            return;
        }

        int[] hull = new int[MAX_POINTS];
        int hullCount = 0;

        int leftmost = 0;
        for (int i = 1; i < n; i++) {
            if (points[i].x < points[leftmost].x) {
                leftmost = i;
            }
        }

        int p = leftmost;
        do {
            hull[hullCount++] = p;
            int q = (p + 1) % n;
            for (int i = 0; i < n; i++) {
                if (orientation(points[p], points[i], points[q]) == 2) {
                    q = i;
                }
            }
            p = q;
        } while (p != leftmost);

        System.out.print("Convex Hull: ");
        for (int i = 0; i < hullCount; i++) {
            System.out.print("(" + points[hull[i]].x + ", " + points[hull[i]].y + ") ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of points: ");
        int n = scanner.nextInt();
        if (n <= 0 || n > MAX_POINTS) {
            System.out.println("Invalid number of points.");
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
