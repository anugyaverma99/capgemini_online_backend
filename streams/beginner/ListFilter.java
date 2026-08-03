package streams.beginner;

import java.util.Arrays;
import java.util.List;

public class ListFilter {
    public static void main(String[] args) {
        List<String>names=Arrays.asList("anugya","ashok","ashu","pragya","kanha");
        names.stream().filter(name->name.startsWith("a")).forEach(n->System.out.println(n));
    }
}
