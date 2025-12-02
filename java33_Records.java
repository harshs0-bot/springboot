// A record is a special kind of class in Java that is:
// Immutable by default (you can’t change fields after creation)
// Used mainly to hold data (like DTOs, response objects, etc.)
// Automatically gives you:
// public fields (called components)
// A full constructor
// Getters (called accessor methods)
// equals(), hashCode(), and toString() implementations

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

record Employee(String name,int age,double salary){}//1st record class

record product(String name,double price){ //custom constructor and method
    public product{
        if(price<0){
            throw new IllegalArgumentException("Price cannot be negative!");
        }
    }
    public String formattedPrice(){
        return "R"+String.format("%.2f", price);
    }
}

//records in collections + streams
record student(String name,int marks){}

public class java33_Records {
    public static void main(String[] args) {
        // class employee
        Employee e1=new Employee("Harsh",23,50000);
        System.out.println(e1.name());
        System.out.println(e1.age());
        System.out.println(e1);

        // class product
        product p=new product("laptop", 60000);
        System.out.println(p.formattedPrice());

        //class student
        List<student>stu=List.of(
            new student("harsh", 90),
            new student("amit", 70),
            new student("Zara", 95)
        );
        //filter top scores
        List<student>toppers=stu.stream()
        .filter(s->s.marks()>80)
        .collect(Collectors.toList());
        //printing the list
        toppers.forEach(System.out::println);
    }
}
