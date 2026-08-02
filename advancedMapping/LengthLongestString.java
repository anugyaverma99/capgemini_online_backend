// Get the length of the longest string in a list.

package advancedMapping;

import java.util.ArrayList;
import java.util.List;

public class LengthLongestString {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>();
        words.add("apple");
        words.add("banana");
        words.add("kiwi");
        words.add("watermelon");
        words.add("fig");

        int max_length= words.stream().mapToInt(w->w.length()).max().getAsInt();
        System.out.println(max_length);
    }
    
}
