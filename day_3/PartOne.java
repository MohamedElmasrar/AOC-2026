package day_3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PartOne {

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

        int n = grid.size();
        int m = grid.get(0).size();
        int total_squares = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid.get(i).get(j).equals('#')) {
                    for (int len = 1; i + len < n && j + len < m; len++) {
                        if (square(i, j, len, grid)) {
                            total_squares += 1;
                        }
                    }
                }
            }
        }

        System.out.println(total_squares);

        sc.close();
    }

    public static boolean square(int i, int j, int len, List<List<Character>> grid) {

        return grid.get(i).get(j + len).equals('#') &&
               grid.get(i + len).get(j).equals('#') &&
               grid.get(i + len).get(j + len).equals('#');
    }
}
