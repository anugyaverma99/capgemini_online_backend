package parallelStreams;

import java.util.List;
import java.util.stream.IntStream;

public class SumOfSquares {
    public static void main(String[] args){
        List<Integer>num=IntStream.rangeClosed(1, 1000000).mapToObj(l->l).toList();
        long sum=num.parallelStream().mapToLong(i->i*i).sum();
        System.out.println(sum);
    }
    
}
