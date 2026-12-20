package main.java.december2026.stream;

import java.time.LocalDate;
import java.util.List;

public class BasicOperations {

    // Find all employees belonging to the IT department
    public static void findEmployeesWorkingInIT(List<Employee> employees){

        employees.stream().filter(employee -> employee.department().equals("IT"))
                .forEach(System.out::println);

    }

    // Find employees whose salary is greater than 80,000
    public static void findEmployeesWithSalaryMoreThan80000(List<Employee> employees){

        employees.stream().filter(employee -> employee.salary()>80000)
                .forEach(System.out::println);

    }


    // Find all employees from Bangalore
    public static void findEmployeesWithParticularCity(List<Employee> employees, String city){

        employees.stream().filter(employee -> employee.city().equals(city))
                .forEach(System.out::println);

    }

    // Get a list of employee names only
    public static void employeesName(List<Employee> employees){

        employees.stream().map(Employee::name).forEach(System.out::println);


    }


    // Get all employee salaries

    public static void employeesSalaries(List<Employee> employees){

        employees.stream().map(Employee::salary).forEach(System.out::println);


    }

    // Count the total number of employees

    public static void countTotalNumberOfEmployees(List<Employee> employees){

      long count =  employees.stream().count();
        System.out.println(count);
    }

    // Find all employees older than 30
    public static void filterEmployeesByAge(List<Employee> employees, int age){

        employees.stream().filter(employee -> employee.age()>age)
                .forEach(System.out::println);
    }

    // Find employees who are currently active

    public static void filterEmployeesByStatus(List<Employee>employees){
        employees.stream().filter(employee -> employee.active())
                .forEach(System.out::println);
    }


    // Find employees who joined after 2020
    public static void filterJoiningDate(List<Employee> employees){
        employees.stream().filter(employee -> employee.joiningDate().isAfter(LocalDate.of(2020, 12, 31)))
                .forEach(System.out::println);

    }

    // Convert all employee names to uppercase

    public static void transformName(List<Employee> employees){

        employees.stream().map(employee -> employee.name().toUpperCase())
                .forEach(System.out::println);
    }

    public static void main(String[] args) {
        List<Employee> employees = EmployeeData.getEmployees();
        findEmployeesWorkingInIT(employees);

        findEmployeesWithSalaryMoreThan80000(employees);

        findEmployeesWithParticularCity(employees,"Bangalore");

        employeesName(employees);

        employeesSalaries(employees);

        countTotalNumberOfEmployees(employees);

        filterEmployeesByAge(employees,30);

        filterEmployeesByStatus(employees);

        filterJoiningDate(employees);

        transformName(employees);
    }


}
