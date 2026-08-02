//Extract names of employees earning more than average salary.
package advancedMapping;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class averageSalary{
    public static void main(String args[]){

    List<Employee>employees=new ArrayList<>();
        employees.add(new Employee(1, "Alice", 55000));
        employees.add(new Employee(2, "Bob", 42000));
        employees.add(new Employee(3, "Charlie", 68000));
        employees.add(new Employee(4, "Diana", 39000));
        employees.add(new Employee(5, "Ethan", 71000));

        //average salary of employees
       double salAvg= employees.stream().mapToDouble(e->e.getSalary()).average().getAsDouble();
       List<String>names=employees.stream().filter(e->e.getSalary()>salAvg).map(e->e.getName()).collect(Collectors.toList());
       System.out.println(names);

    }
}