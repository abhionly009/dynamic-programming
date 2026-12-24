package main.java.december2026.DesignPatterns.builder;

public class Employee {

    private String name;
    private String department;
    private double salary;
    private String city;
    private int age ;

    private Employee(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.department = builder.department;
        this.salary = builder.salary;
        this.city = builder.city;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", city='" + city + '\'' +
                ", age=" + age +
                '}';
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public String getCity() {
        return city;
    }

    public int getAge() {
        return age;
    }

    public static class Builder{
        private String name;
        private String department;
        private double salary;
        private String city;
        private int age;

        public Builder name(String name){
            this.name = name;
            return this;
        }

        public Builder age(int age){
            this.age = age;
            return this;
        }

        public Builder department(String department){
            this.department = department;
            return this;
        }

        public Builder salary(double salary){
            this.salary = salary;
            return this;
        }

        public Builder city(String city){
            this.city = city;
            return this;
        }

        public Employee build(){
            return new Employee(this);
        }

    }
}
