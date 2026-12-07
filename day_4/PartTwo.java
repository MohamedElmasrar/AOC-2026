package day_4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class PartTwo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = "";
        while (sc.hasNext()) {
            input = input.concat(sc.next());
        }

        for (int instructions = 1;; instructions++) {
            List<Set<Character>> parts = new ArrayList<>();
            for (int i = 0; i < instructions; i++) {
                parts.add(new HashSet<>());
            }
            for (int i = 0; i < input.length(); i++) {
                if (input.charAt(i) != '?') {
                    parts.get(i % instructions).add(input.charAt(i));
                }
            }
            boolean good = true;
            for (int i = 0; i < parts.size(); i++) {
                if (parts.get(i).size() > 1) {
                    good = false;
                    break;
                }
            }
            if (good) {
                System.out.println(instructions);
                break;
            }
        }
        sc.close();
    }
}
