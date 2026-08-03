package parallelStreams;

import java.util.List;
import java.util.stream.IntStream;

public class MaximumElement {
    public static void main(String[] args) {
         List<Integer>num=IntStream.rangeClosed(1, 1000000).mapToObj(l->l).toList();
        int max=num.parallelStream().mapToInt(i->i).max().getAsInt();
        System.out.println(max);
    }
}
