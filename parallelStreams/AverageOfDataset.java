package parallelStreams;

import java.util.List;
import java.util.stream.IntStream;

public class AverageOfDataset {
    public static void main(String[] args) {
        List<Integer>num=IntStream.rangeClosed(1,1000000 ).mapToObj(i->i).toList();
        long starttime1=System.nanoTime();
        num.stream().mapToLong(n->n).average();
        long endTime1=System.nanoTime();

          long starttime2=System.nanoTime();
        num.parallelStream().mapToLong(n->n).average();
        long endTime2=System.nanoTime();

        System.out.println("without parallel stream " +(endTime1-starttime1));
        System.out.println("with parallel stream "+(endTime2-starttime2));
    }
}

