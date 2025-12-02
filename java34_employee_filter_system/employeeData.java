package java34_employee_filter_system;

import java.util.*;

public class employeeData {
    public static List<employee> getemployees(){
        return List.of(
            new employee("Harsh", "IT", 75000, 26),
            new employee("Amit", "HR", 85000, 22),
            new employee("Zara", "Finance", 55000, 20),
            new employee("Deepak", "IT", 25000, 21),
            new employee("Riya", "Finance", 95000, 26)
        
        );
    }
}
