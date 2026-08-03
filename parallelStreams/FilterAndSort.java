package parallelStreams;

import java.util.List;
import java.util.stream.IntStream;

public class FilterAndSort {
    public static void main(String[] args) {
       List<Integer>num=IntStream.rangeClosed(1,1000000 ).mapToObj(i->i).toList();
        long starttime1=System.nanoTime();
        num.parallelStream().filter(n->n%2==0).sorted().toList();
        long endTime1=System.nanoTime(); 

         long starttime2=System.nanoTime();
        num.parallelStream().filter(n->n%2==0).sorted().toList();
        long endTime2=System.nanoTime();

        System.out.println("without parallel stream " +(endTime1-starttime1));
        System.out.println("with parallel stream "+(endTime2-starttime2));
    }
    }

