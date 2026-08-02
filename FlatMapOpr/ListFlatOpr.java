package FlatMapOpr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListFlatOpr {
    public static void main(String[] args) {
        List<List<Integer>> numberLists = new ArrayList<>();
        numberLists.add(Arrays.asList(1, 2, 3));
        numberLists.add(Arrays.asList(4, 5));
        numberLists.add(Arrays.asList(6, 7, 8, 9));
        numberLists.add(Arrays.asList(10));

        List<Integer>flatList=numberLists.stream().flatMap(i->i.stream()).collect(Collectors.toList());
        System.out.println(flatList);
    }
}
