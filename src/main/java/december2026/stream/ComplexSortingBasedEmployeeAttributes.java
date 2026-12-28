package main.java.december2026.stream;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ComplexSortingBasedEmployeeAttributes {

    // Sort employees by department and then by salary ascending
    public static void sortByDepartmentThenSalary(List<Employee> employees){
        employees.stream().sorted(Comparator.comparing(Employee::department).thenComparing(Employee::salary))
                .toList()
                .forEach(System.out::println);
    }

    // Sort employees by salary descending. If salaries are equal, sort by name alphabetically.

    public static void sortBySalaryInDescendingIfSalariesAreEqualSortByNameAscending(List<Employee>employees){

        employees.stream().sorted(Comparator.comparing(Employee::salary).reversed().thenComparing(Employee::name))
                .toList()
                .stream()
                .map(employee ->   employee.name() +" " + employee.salary() )
                .forEach(System.out::println);


    }

    // Sort employees by age ascending and salary descending.

    public static void sortEmployeeByAgeAscANDSalaryDesc(List<Employee> employees){

        employees.stream().sorted(Comparator.comparing(Employee::age).thenComparing(Employee::salary,Comparator.reverseOrder()))
                .toList()
                .stream()
                .map(employee -> employee.name() +" " + employee.age() +" " +employee.salary())
                .forEach(System.out::println);

    }

    // 13. Find the highest-paid employee in each department.

    public static void findHighestPaidEmployeeInEachDepartment(List<Employee> employees){

        employees.stream()
                .collect(Collectors.groupingBy(Employee::department,
                        Collectors.maxBy(Comparator.comparing(Employee::salary))
                        ))
                .entrySet().stream()
                .map(Map.Entry::getValue)
                .map(employee -> employee.get().name() +" from  "  + employee.get().department().toUpperCase() +" has highest salary  " + employee.get().salary() )
                .forEach(System.out::println);

    }

    public static void main(String[] args) {

       List<Employee> employees =  EmployeeData.getEmployees();
        sortByDepartmentThenSalary(employees);
        sortBySalaryInDescendingIfSalariesAreEqualSortByNameAscending(employees);

        sortEmployeeByAgeAscANDSalaryDesc(employees);

        findHighestPaidEmployeeInEachDepartment(employees);
    }
}
