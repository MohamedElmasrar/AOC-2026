package day_1;

import java.util.*;
import java.util.stream.Collectors;

public class PartTwo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Long> ids = new ArrayList<>();
        while (sc.hasNext()) {
            ids.add(sc.nextLong());
        }

        Map<Long, Integer> counts = new HashMap<>();
        ids.forEach(id -> {
            counts.put(id, counts.getOrDefault(id, 0) + 1);
        });

        List<Long> uniqueIds =
                ids.stream().distinct().collect(Collectors.toCollection(ArrayList::new));
        uniqueIds.sort((x, y) -> counts.get(x).compareTo(counts.get(y)));
        System.out.println(uniqueIds.get(0) * uniqueIds.get(1) * uniqueIds.get(2));

        sc.close();
    }
    
}
