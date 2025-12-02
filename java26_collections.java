//              Collection
//     ┌──────────┬───────────┐
//    List       Set        Queue
// also have map(key,value)

import java.util.*;
public class java26_collections {
    public static void main(String[] args) {
        // List:
        // arraylist
        // linkedlist
        // vector
        List<String> fruits=new ArrayList<>(); 
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Bnana");
        fruits.add("Apple"); // duplicate allowed
        
        System.out.println(fruits);
        System.out.println(fruits.get(1));

        fruits.remove("Apple");
        fruits.remove(1);

        System.out.println(fruits);

        //interating through list
        for(String s:fruits){
            System.out.println(s);
        }

        //set
        // hashset (unorder)
        // linkedlisthashset (keeps insertion order)
        // treeset (sorted order)

        Set<String>names=new HashSet<>();
        names.add("harsh");
        names.add("hemanshu");
        names.add("nikhil");
        names.add("saksham");
        names.add("saksham");

        System.out.println(names);

        // queue:
        // LinkedList (can act as queue)
        // PriorityQueue (ordered by priority)
        Queue<String>queue=new LinkedList<>();
        queue.add("A");
        queue.add("B");
        queue.add("C");
        queue.add("A");
        System.out.println(queue);
        System.out.println(queue.poll());// removes the head of queue and print it 
        System.out.println(queue.peek());// shows head 
        System.out.println(queue);

        // Map:
        // HashMap (unordered)
        // LinkedHashMap (insertion order)
        // TreeMap (sorted by keys)
        Map<Integer,String>map=new HashMap<>();
        map.put(1, "harsh");
        map.put(2, "amrit");
        map.put(3, "raj");
        map.put(2, "harshhh");

        System.out.println(map);
        System.out.println(map.get(1));
        map.remove(3);
        System.out.println(map.containsKey(3));
        System.out.println(map);
    }
}
