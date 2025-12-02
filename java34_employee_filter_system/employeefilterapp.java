
package java34_employee_filter_system;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
public class employeefilterapp {
    public static void main(String[] args) {
        List<employee>emp=employeeData.getemployees();

        System.out.println("All employees: ");
        emp.forEach(System.out::println);

        //1. high earners
        System.out.println("High Earners(>60000):");
        emp.stream()
        .filter(employeepredicates.ishighearner)
        .forEach(System.out::println);

        //2.  it department employees
        System.out.println("IT Department: ");
        emp.stream()
        .filter(employeepredicates.isitdept)
        .forEach(System.out::println);

        //3. young + high earners
        System.out.println("Young & High Earners:");
        emp.stream()
        .filter(employeepredicates.ishighearner.and(employeepredicates.isyoung))
        .forEach(System.out::println);

        //4. collect names of finance employees
        List<String>finames=emp.stream()
        .filter(e->e.department().equalsIgnoreCase("Finance"))
        .map(employee::name)
        .collect(Collectors.toList());
        System.out.println("Finance Department Names: "+finames);

    }
}
