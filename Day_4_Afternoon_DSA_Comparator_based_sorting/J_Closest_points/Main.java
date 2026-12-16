package J_Closest_points;
import java.util.*;

public class Main {
    static class Point {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int X = sc.nextInt();
        int Y = sc.nextInt();

        List<Point> points = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            points.add(new Point(x, y));
        }

        Collections.sort(points, new Comparator<Point>() {
            @Override
            public int compare(Point a, Point b) {

                long dxA = (long) a.x - X;
                long dyA = (long) a.y - Y;

                long dxB = (long) b.x - X;
                long dyB = (long) b.y - Y;

                long distA = dxA * dxA + dyA * dyA;
                long distB = dxB * dxB + dyB * dyB;

                if (distA != distB) {
                    return Long.compare(distA, distB);
                } else if (a.x != b.x) {
                    return Integer.compare(a.x, b.x);
                } else {
                    return Integer.compare(a.y, b.y);
                }
            }
        });

        for (Point point : points) {
            System.out.println(point.x + " " + point.y);
        }

        sc.close();
    }
}