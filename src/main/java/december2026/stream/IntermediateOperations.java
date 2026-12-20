package main.java.december2026.stream;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class IntermediateOperations {


    // Sort employees by salary in ascending order

    public static void sortSalaryInAscending(List<Employee> employees){

        employees.stream().sorted(Comparator.comparing(Employee::salary))
                .map(Employee::salary)
                .forEach(System.out::println);
    }

    // Sort employees by salary in descending order

    public static void sortSalaryInDescending(List<Employee> employees){
        employees.stream().sorted(Comparator.comparing(Employee::salary).reversed())
                .map(Employee::salary)
                .forEach(System.out::println);
    }

    // Find the top 5 highest-paid employees
    public static void topNEmployeesBasedOnSalary(List<Employee> employees, int nth){

        employees.stream()
                .sorted(Comparator.comparing(Employee::salary).reversed())
                .limit(nth)
                .map(Employee::salary)
                .forEach(System.out::println);
    }


    // Find the second-highest salary

    public static void secondHighestSalary(List<Employee> employees){

        employees.stream().sorted(Comparator.comparing(Employee::salary).reversed())
                .skip(1).limit(1).map(Employee::salary)
                .forEach(System.out::println);

    }

    // Find the youngest employee

    public static void findYoungestEmployee(List<Employee> employees){
        employees.stream().sorted(Comparator.comparing(Employee::age))
                .limit(1)
                .forEach(System.out::println);
    }

    // Find the oldest employee

    public static void findOldestEmployee(List<Employee> employees){
        employees.stream().sorted(Comparator.comparing(Employee::age).reversed())
                .limit(1)
                .forEach(System.out::println);
    }


    //Find employees whose names start with A
    public static void findEmployeeStartWith(List<Employee> employees, String ch){
        employees.stream().filter(employee -> employee.name().startsWith(ch))
                .forEach(System.out::println);

    }


    // Get distinct department names
    public static void distinctDepartment(List<Employee> employees){

        employees.stream().map(Employee::department)
                .distinct().
                forEach(System.out::println);
    }


    // Find the average salary of all employees

    public static void averageSalaryOfEmployees(List<Employee> employees){
        Double collect = employees.stream()
                .collect(Collectors.averagingDouble(Employee::salary));

        System.out.println(collect);

    }

    // Find the total salary expenditure

    public static void totalSalaryExpenditure(List<Employee> employees){

        Double collect = employees.stream().collect(Collectors.summingDouble(Employee::salary));

        System.out.println(collect);

    }


    public static void main(String[] args) {

        List<Employee> employees = EmployeeData.getEmployees();

        sortSalaryInAscending(employees);

        sortSalaryInDescending(employees);

        topNEmployeesBasedOnSalary(employees,5);

        secondHighestSalary(employees);

        findYoungestEmployee(employees);

        findOldestEmployee(employees);

        findEmployeeStartWith(employees,"A");

        distinctDepartment(employees);

        averageSalaryOfEmployees(employees);

        totalSalaryExpenditure(employees);
    }

}
