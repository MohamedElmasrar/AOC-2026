package day_4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class PartOne {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int total_instructions = 0;

        while (sc.hasNext()) {
            char[] code = sc.next().toCharArray();

            for (int instructions = 1;; instructions++) {
                List<Set<Character>> parts = new ArrayList<>();
                for (int i = 0; i < instructions; i++) {
                    parts.add(new HashSet<>());
                }
                for (int i = 0; i < code.length; i++) {
                    if (code[i] != '?') {
                        parts.get(i % instructions).add(code[i]);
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
                    total_instructions += instructions;
                    break;
                }
            }
        }

        System.out.println(total_instructions);

        sc.close();
    }
}
