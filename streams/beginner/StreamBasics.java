package streams.beginner;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamBasics {
    public static void main(String[] args) {
        List<String>list=Arrays.asList("apple",null,"banana","orange",null);
        List<Integer> num=Arrays.asList(1,2,3,4,56,34,14,78);

        // FILTER OUT NULL VALUES

       // list.stream().filter(l->l!=null).forEach(System.out::println);

       //FILTER STRING WITH LENGTH GREATER THAN 5
       // list.stream().filter(l->l!=null).filter(l->l.length()>5).forEach(System.out::println);

       //CONVERT ALL STRINGS TO UPPERCASE
       // list.stream().filter(l->l!=null).map(str->str.toUpperCase()).forEach(System.out::println);

       //CONVERT LIST OF INTEGERS INTO THEIR SQUARES
       //num.stream().map(i->i*i).forEach(System.out::println);

       //CONVERT LIST OF STRINGS TO THEIR LENGTHS
       //List<Integer>newList=list.stream().filter(l->l!=null).map(s->s.length()).collect(Collectors.toList());
       //System.out.println(newList);


       //CONVERT LIST OF TEMP.IN CELCIUS TO FAHRENHEIT
       List<Double>temp=Arrays.asList(89.3,12.0,4.0,45.0,37.0,67.5);
       temp.stream().map((t->t*9/5)+32).forEach(System.out::println);
       

     }
}
