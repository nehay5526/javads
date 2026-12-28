import java.io.ObjectInputStream;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TestCopy {
    public static void main(String... args){
        System.out.println("hello");
        //use map in multithreaed
        TreeSet<Object> ht = new TreeSet((a, b) -> {
            if (a == null) return -1;
            if (b == null) return 1;
             if (a == b) return 0;
            return a.toString().compareTo(b.toString());
        });
        ht.add("test1");
        ht.add(1234);
        ht.add("test2");
        ht.add(null);
        ht.add("test1");
        System.out.println(ht);


 
 
    }
    
}
