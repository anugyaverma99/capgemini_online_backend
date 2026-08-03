package parallelStreams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class GroupDataset {
    public static void main(String[] args) {
        List<Integer>num=IntStream.rangeClosed(1, 1000000).mapToObj(l->l).toList();
        Map<String,List<Integer>>map=num.parallelStream().collect(Collectors.groupingBy(n->n%2==0?"Even":"Odd"));
        System.out.println(map.get("Even").size());
        System.out.println(map.get("Odd").size());

    }
}
