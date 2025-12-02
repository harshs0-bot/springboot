package java34_employee_filter_system;

import java.util.function.*;
public class employeepredicates {
    public static Predicate<employee> ishighearner=e->e.salary()>60000;
    public static Predicate<employee> isitdept=e->e.department().equalsIgnoreCase("IT");
    public static Predicate<employee> isyoung=e->e.age()<28;
    
}
