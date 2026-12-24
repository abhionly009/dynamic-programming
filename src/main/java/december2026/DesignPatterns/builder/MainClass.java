package main.java.december2026.DesignPatterns.builder;

public class MainClass {

    public static void main(String[] args) {

        Employee employee = new Employee.Builder()
                .name("Abhinandan")
                .age(34)
                .department("IT")
                .salary(350000)
                .build();


        System.out.println(employee);
    }
}
