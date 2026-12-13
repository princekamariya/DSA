package F_Sort_points;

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
        List<Point> points = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            points.add(new Point(x, y));
        }

        Collections.sort(points, new Comparator<Point>() {
            @Override
            public int compare(Point a, Point b) {
                if(a.x != b.x) {
                    return a.x - b.x;
                } else {
                    return a.y - b.y;
                }   
            }            
        });

        for (Point point : points) {
            System.out.println(point.x + " " + point.y);
        }

        sc.close();
    }
}
