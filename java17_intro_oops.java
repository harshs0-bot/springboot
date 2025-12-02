// Noun -> class -> employee
// adjective ->attributes -> name , age, salary
// verb -> methods -> getSalary(),increment()
// PIEA -> Polymorphism,inheritance,encapsulation,abstraction

class Employee{
    int id;
    int salary;
    String name; 

    public int getSalary(){
        return salary;
    }
    public void print_details(){
        System.out.println("My id is "+ id);
        System.out.println("My Salary is "+ salary);
        System.out.println("MY name is : "+name);
    }
}
public class java17_intro_oops {
    public static void main(String[] args) {
        System.out.println("This is our custom class");   

        Employee harsh=new Employee();// creating the object of Employee class
        harsh.id=25; 
        harsh.salary=34;            //setting attributes
        harsh.name="harsh sharma";
        // harsh.print_details();
        
        Employee jhon=new Employee();
        jhon.id=26;
        jhon.salary=12;
        jhon.name="Jhon singh";
        int salary=jhon.getSalary();
        System.out.println(salary);
        // jhon.print_details();
           
    }
}
