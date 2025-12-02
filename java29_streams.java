// A Stream in Java is a sequence of elements that supports functional-style operations 
// (like map, filter, reduce) on data.
import java.util.*;
import java.util.stream.Stream;
public class java29_streams {
    public static void main(String[] args) {
        //old way 
        List<Integer>nums=List.of(1,2,3,4,5);
        List<Integer>even=new ArrayList<>();
        for(int n:nums){
            if(n%2==0) even.add(n*2);
        }
        System.out.println(even);

        ///////////with streams way /////////////////////
        //filter()
        //map()
        //toList() and many more
        List<Integer>nums2=List.of(1,2,3,4,5);

        List<Integer> even2 =nums2.stream()
                                           .filter(n->n%2==0)
                                           .map(n->n*2)
                                           .toList();
        System.out.println(even2);

        // CREATING STREAMS-----------
        // 1. from collections
        List<String>names=List.of("harsh","amit","shahrukh");
        Stream<String>st=names.stream();

        // 2. from arrays
        int[] arr={1,2,3};
        Arrays.stream(arr);

        //3. from static methods
        Stream<Integer> s=Stream.of(10,20,30);

        // INTERMEDIATE----------------
        // Intermediate operations return another Stream (you can chain them).

        // (A) filter()
        // Keeps only elements that satisfy a condition.
        
        List<Integer>nums3=List.of(1,2,3,4,5);
        nums3.stream()
        .filter(n->n%2==0)
        .forEach(System.out::println);

        // (B)map()
        // Transforms each element
        List<String>names2=List.of("harsh","nikhil");
        names2.stream()
        .map(String::toUpperCase)
        .forEach(System.out::println);

        // (C)sorted()
        // sort elements
        List<Integer>nums4=List.of(5,1,3,2);
        nums4.stream()
        .sorted()
        .forEach(System.out::println);

        //custom comparator
        nums4.stream()
        .sorted((a,b)->b-a)
        .forEach(System.out::println);

        // (D)distict()
        // removes duplicates
        List<Integer>nums5=List.of(1,2,3,3,4,5,6,6);
        nums5.stream()
        .distinct()
        .forEach(System.out::println);

        // (E) Limit()/skip()
        Stream.of(10,20,30,40,50,60)
        .limit(3)
        .forEach(System.out::println);

        // Terminal Operations
        //1. forEach()
        //2. collect()
        //3. count()
        //4. reduce()
        int sum=Stream.of(1,2,3,4,5)
        .reduce(0,(a,b)->a+b);
        System.out.println("the sum is "+sum);

        // chaining example
        List<String>names6=List.of("harsh","amit","rohit","aman");
        List<String>res=names6.stream()
        .map(String::toUpperCase)
        .filter(n->n.startsWith("A"))
        .sorted()
        .toList();
        // .forEach(System.out::println);

        System.out.println(res);
    }
}
