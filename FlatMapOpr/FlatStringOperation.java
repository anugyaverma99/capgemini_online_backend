package FlatMapOpr;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatStringOperation {
    public static void main(String[] args) {
        List<String[]> arrayList = new ArrayList<>();
arrayList.add(new String[]{"apple", "banana"});
arrayList.add(new String[]{"kiwi", "mango", "grape"});
arrayList.add(new String[]{"fig"});
arrayList.add(new String[]{"cherry", "date"});
 List<String> fruits=arrayList.stream().flatMap(i->Arrays.stream(i)).collect(Collectors.toList());
 System.out.println(fruits);
    }
}
