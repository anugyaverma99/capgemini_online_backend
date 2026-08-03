package streams.beginner;

import java.util.Arrays;
import java.util.List;

public class NumberGreatrThan10 {
    public static void main(String[] args) {
        List<Integer> number=Arrays.asList(12,5,6,24,7,11,9,89,98);
        number.stream().filter(n->n>10).forEach(System.out::println);
    }
}
