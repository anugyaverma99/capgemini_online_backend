package advancedMapping;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ListOfDepartments {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Alice", 55000, "IT"));
        employees.add(new Employee(2, "Bob", 42000, "HR"));
        employees.add(new Employee(3, "Charlie", 68000, "IT"));
        employees.add(new Employee(4, "Diana", 39000, "Finance"));
        employees.add(new Employee(5, "Ethan", 71000, "HR"));
        employees.add(new Employee(6, "Fiona", 60000, "Finance"));
        employees.add(new Employee(7, "George", 50000, "IT"));

        List<String>departments=new ArrayList<>();
        departments=employees.stream().map(e->e.getDept()).distinct().collect(Collectors.toList());
        System.out.println(departments);
        


    }
}
