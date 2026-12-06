package day_2;

import java.util.Scanner;
import java.util.List;

public class PartOne {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String program = sc.next();
        List<Character> colors = List.of('r', 'o', 'y', 'g', 'b', 'v');

        char current = 'r';
        int total_distance = 0;

        for (char c : program.toCharArray()) {
            if (c == current) {
                total_distance += 6;
            } else {
                total_distance += (colors.indexOf(c) - colors.indexOf(current) + 6) % 6;
                current = c;
            }
        }
        System.out.println(total_distance);
        sc.close();
    }
}