package main.java.december2026.serialization;

import java.io.Serializable;

public class Employee extends Person implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private double salary;
    private String department;
    private transient String password;


    /**
     *
    Edge case 1
     private int id change to private String id; and You keep serialVersionUID = 1L.
     Deserialization fails with an exception.
     */

    public Employee(int id, String name, double salary,String department, String password) {

        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.password= password;

//        System.out.println("Employee constructor called");

    }

    /**
     * Constructor of class will not be called during deserialization
     */
    public Employee() {
        System.out.println("Employee constructor called");
    }


    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }


}
