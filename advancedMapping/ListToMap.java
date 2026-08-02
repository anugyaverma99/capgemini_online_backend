//Convert a list of strings to a map (string → length).

package advancedMapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListToMap {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>();
        words.add("apple");
        words.add("banana");
        words.add("kiwi");
        words.add("watermelon");
        words.add("fig");
        Map<String,Integer>map=new HashMap<>();
        for(int i=0;i<words.size();i++){
            map.put(words.get(i),words.get(i).length());
        }
        System.out.println(map);
    }
    
}
