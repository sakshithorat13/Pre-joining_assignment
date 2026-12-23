package collections;

import java.util.*;

public class all_collections {
    public static void main(String[] args) {
        //List
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(55);
        list.add(90);
        list.add(30);
        System.out.println(list);
        
        System.out.println(list.get(1));
        list.remove(1);
        System.out.println(list);

        //set
        Set<Integer> set = new HashSet<>();
        set.add(101);
        set.add(102);
        set.add(101);
        System.out.println(set);

        //Map
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Sakshi");
        map.put(2, "Rohit");
        System.out.println(map);
        System.out.println(map.get(1));
    }
    
}
