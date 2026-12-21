package main.java.december2026.stream;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GroupingAndCollectors {


    // Group employees by department
    public static void groupEmployeesByDepartment(List<Employee> employees){

        Map<String, List<String>> result = employees.stream()
                .collect(Collectors.groupingBy(Employee::department,
                Collectors.mapping(Employee::name, Collectors.toList())
        ));

        result.forEach((department,names)->{
            System.out.println(department + " - " + names);
        });

    }

    // Count employees in each department

    public static void  countEmployeesInEachDepartment(List<Employee> employees){

        Map<String, Long> result = employees.stream().collect(Collectors.groupingBy(Employee::department,
                Collectors.counting()
        ));

        result.forEach((department, count)->{
            System.out.println(department +" - "+ count);
        });

    }


    // Find the average salary department-wise
    public static void findAverageSalaryDepartmentWise(List<Employee> employees){
        Map<String, Double> collect = employees.stream().collect(Collectors.groupingBy(Employee::department,
                Collectors.averagingDouble(Employee::salary)
        ));

        collect.forEach((department, salaries)->{
            System.out.println(department +" - "+ salaries);
        });

    }

//    Find the highest-paid employee in each department.

    public static void findHighestSalaryInEachDepartment(List<Employee> employees){

        Map<String, Optional<Employee>> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::department,
                Collectors.maxBy(Comparator.comparing(Employee::salary))

        ));

        collect.forEach((dept,maxSal)->{
            System.out.println(dept +" - "+ maxSal);
        });

    }


    // Partition employees into active and inactive

    public static void partition(List<Employee> employees){

        Map<Boolean, List<String>> collect = employees.stream().collect(Collectors.partitioningBy(Employee::active,
                Collectors.mapping(Employee::name, Collectors.toList())
        ));

        collect.forEach((active,list)->{
            System.out.println(active +" - " + list);
        });

    }

    public static void main(String[] args) {

        List<Employee> employees = EmployeeData.getEmployees();

        groupEmployeesByDepartment(employees);

        countEmployeesInEachDepartment(employees);

        findAverageSalaryDepartmentWise(employees);

        findHighestSalaryInEachDepartment(employees);

        partition(employees);
    }
}
