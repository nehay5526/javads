import java.io.ObjectInputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {
    public static void main(String... args){
        System.out.println("hello");
        //use map in multithreaed
        TreeSet<Object> ht = new TreeSet<>();
        ht.add("test1");
         ht.add(1234); 
           ht.add("test2");
         ht.add(null);
       ht.add("test1");
         System.out.println(ht);


        List<Integer> list = List.of(8,6,9,5,3,2,8,9,6,4,1,3);
 
//print elements which are not repeated, print them in the same order they appear
 
//o/p : {5,2,4,1}
      List<Integer> answer =  list.stream()
        .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
        .entrySet()
        .stream()
        .filter(m->m.getValue()==0)
        .map(m->m.getKey())
        .collect(Collectors.toList());


            System.out.println(ht);
    }
    
}
