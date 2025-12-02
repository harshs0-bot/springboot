// A Lambda Expression is basically a short way to write an anonymous method (a method without a name).
// It helps make your code clean and concise — especially when used with Streams, 
// Collections, or Functional Interfaces.

import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

interface greeting{
    void sayHello();
}

interface addable{
    int add(int a,int b);
}

//////////////////////////////////////////////////////main class//////////////////////////////////////////////////////////////////////
public class java30_lambda {
    public static void main(String[] args) {
        greeting g=()->System.out.println("hello buddy");
                 //(parameter_list) -> { body }

        g.sayHello();
        // add two numbers
        addable ad=(a,b)->a+b;
        System.out.println(ad.add(5, 10));

        // using Lambdas with collections
        List<String>names=List.of("harsh","rohan","aditi");
        names.forEach(n->System.out.println("hello "+n));
        
        // using lambdas with stream
        List<Integer>numbers=List.of(1,2,3,4,5);
        numbers.stream()
        .filter(n->n%2==0)
        .forEach(System.out::println);

        // ready-to-use functional interfaces
        // predicate,function,consumer,supplier,bifunction
        
        //1. predicate
        Predicate<Integer>isadult=age->age>=18;
        System.out.println(isadult.test(20)); // true;

        //2. function
        Function<String,Integer> length=s->s.length();
        System.out.println(length.apply("harsh")); //5

        //3. consumer
        Consumer<String>greet=name->System.out.println("Hi, "+name);
        greet.accept("harsh");

        //4. supplier
        Supplier<Double>randval=()->Math.random();
        System.out.println(randval.get());

        //5. bifunction
        BiFunction<Integer,Integer,Integer>add=(a,b)->a+b;
        System.out.println(add.apply(5, 100));
    }
}
