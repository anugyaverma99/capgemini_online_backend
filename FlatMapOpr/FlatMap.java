package FlatMapOpr;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FlatMap {
    public static void main(String[] args) {
        Map<String, List<Integer>> map = new HashMap<>();
map.put("A", Arrays.asList(1, 2, 3));
map.put("B", Arrays.asList(4, 5));
map.put("C", Arrays.asList(6, 7, 8));

Collection<List<Integer>>values=map.values();
List<Integer> data=values.stream().flatMap(l->l.stream()).collect(Collectors.toList());
System.out.println(data);

    }
}
