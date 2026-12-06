package day_2;

import java.util.*;

public class PartTwo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Character> colors = List.of('r', 'o', 'y', 'g', 'b', 'v');

        String program = sc.next();
        Map<Character, Integer> count = new HashMap<>();

        for (char c : program.toCharArray()) {
            count.merge(c, 1, Integer::sum);
        }

        char current = 'r';
        int ans = 0;

        for (int i = 0; i < program.length(); i++) {
            int max_distance = 0;
            char furthest_color = '\0';
            for (char c : colors) {
                int distance = ((colors.indexOf(c) - colors.indexOf(current) + 6) % 6);
                distance = (distance == 0 ? 6 : distance);
                if (max_distance < distance
                        && count.getOrDefault(c, 0) > 0) {
                    max_distance = distance;
                    furthest_color = c;
                }
            }
            current = furthest_color;
            ans += max_distance;
            count.merge(furthest_color, -1, Integer::sum);
        }

        System.out.println(ans);
        sc.close();
    }
}