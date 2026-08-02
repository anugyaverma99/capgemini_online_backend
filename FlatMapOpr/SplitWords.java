package FlatMapOpr;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class SplitWords {
    public static void main(String[] args) {
        List<String> sentences = new ArrayList<>();
sentences.add("the quick brown fox");
sentences.add("the fox jumps high");
sentences.add("brown dogs bark loud");
List<String> sen=new ArrayList<>();
sen=sentences.stream().map(s->s.split(" ")).flatMap(i->Arrays.stream(i)).distinct().collect(Collectors.toList());
System.out.println(sen);



    }
}
