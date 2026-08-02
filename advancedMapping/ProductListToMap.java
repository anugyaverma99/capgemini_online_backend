//Convert a list of products to a map (product name → price).

package advancedMapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ProductListToMap {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 55000));
        products.add(new Product("Mouse", 500));
        products.add(new Product("Keyboard", 1200));
        products.add(new Product("Monitor", 8500));
        products.add(new Product("Headphones", 2000));

        Map<String,Double>map=new HashMap<>();
       map= products.stream().collect(Collectors.toMap(m->m.getName(),m->m.getPrice()));
        System.out.println(map);
        
    
    }
    
}
