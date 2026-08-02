package FlatMapOpr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListOrders {
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();

orders.add(new Order(1, Arrays.asList(
        new Item("Laptop", 55000),
        new Item("Mouse", 500))));

orders.add(new Order(2, Arrays.asList(
        new Item("Keyboard", 1200))));

orders.add(new Order(3, Arrays.asList(
        new Item("Monitor", 8500),
        new Item("Headphones", 2000),
        new Item("Mouse", 500))));
    

   List<String>names=orders.stream().map(o->o.getItems()).flatMap(o->o.stream()).map(item->item.getName()).collect(Collectors.toList());
   System.out.println(names);
}
}
