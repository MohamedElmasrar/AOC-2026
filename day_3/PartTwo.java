package day_3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PartTwo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<List<Character>> grid = new ArrayList<>();

        while (sc.hasNext()) {
            List<Character> row = new ArrayList<>();
            for (char c : sc.next().toCharArray()) {
                row.add(c);
            }
            grid.add(row);
        }

        List<Pair> corners = new ArrayList<>();

        int n = grid.size();
        int m = grid.get(0).size();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid.get(i).get(j).equals('#')) {
                    corners.add(new Pair(i, j));
                }
            }
        }

        int total_squares = 0;

        for (int i = 0; i < corners.size(); i++) {
            for (int j = i + 1; j < corners.size(); j++) {
                Pair p1 = corners.get(i);
                Pair p2 = corners.get(j);
                int dx = (p1.x + p2.x);
                int dy = (p1.y + p2.y);
                Pair p3 = new Pair(-(2 * p1.y - dy) + dx, 2 * p1.x - dx + dy);
                Pair p4 = new Pair(-(2 * p2.y - dy) + dx, 2 * p2.x - dx + dy);

                if (p3.x % 2 != 0 || p3.y % 2 != 0 || p4.x % 2 != 0 || p4.y % 2 != 0)
                    continue;

                p3.x /= 2;
                p3.y /= 2;
                p4.x /= 2;
                p4.y /= 2;

                if (valid(p3, n, m) && valid(p4, n, m) && grid.get(p3.x).get(p3.y).equals('#')
                        && grid.get(p4.x).get(p4.y).equals('#')) {
                    total_squares += 1;
                }
            }
        }
        System.out.println(total_squares / 2);

        sc.close();
    }

    public static boolean valid(Pair p, int n, int m) {
        return p.x >= 0 && p.y >= 0 && p.x < n && p.y < m;
    }

    public static class Pair implements Comparable<Pair> {
        public int x;
        public int y;

        public Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int compareTo(Pair other) {
            int comp = Integer.compare(this.x, other.x);
            if (comp != 0) {
                return comp;
            }
            return Integer.compare(this.y, other.y);
        }

        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }
}
