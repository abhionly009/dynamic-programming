package main.java.december2026.stream;

import java.time.LocalDate;
import java.util.List;

public class EmployeeData {
        public static List<Employee> getEmployees() {

            return List.of(

                    new Employee(1, "Rahul", "IT", "Software Engineer", 75000, 28, "Bangalore", true, LocalDate.of(2021, 3, 15)),
                    new Employee(2, "Priya", "HR", "HR Manager", 85000, 35, "Mumbai", true, LocalDate.of(2018, 6, 10)),
                    new Employee(3, "Amit", "IT", "Senior Developer", 120000, 32, "Bangalore", true, LocalDate.of(2017, 2, 20)),
                    new Employee(4, "Sneha", "Finance", "Accountant", 65000, 29, "Pune", true, LocalDate.of(2020, 8, 12)),
                    new Employee(5, "Vikas", "Sales", "Sales Executive", 55000, 26, "Delhi", true, LocalDate.of(2022, 1, 5)),

                    new Employee(6, "Neha", "IT", "Software Engineer", 80000, 27, "Hyderabad", true, LocalDate.of(2021, 7, 18)),
                    new Employee(7, "Arjun", "Marketing", "Marketing Manager", 95000, 36, "Mumbai", true, LocalDate.of(2016, 4, 22)),
                    new Employee(8, "Karan", "Finance", "Financial Analyst", 90000, 31, "Bangalore", true, LocalDate.of(2019, 9, 14)),
                    new Employee(9, "Pooja", "HR", "HR Executive", 50000, 25, "Pune", true, LocalDate.of(2023, 2, 1)),
                    new Employee(10, "Rohit", "IT", "Tech Lead", 150000, 38, "Bangalore", true, LocalDate.of(2015, 11, 9)),

                    new Employee(11, "Anjali", "Sales", "Sales Manager", 110000, 34, "Delhi", true, LocalDate.of(2017, 5, 16)),
                    new Employee(12, "Suresh", "IT", "Junior Developer", 45000, 23, "Chennai", true, LocalDate.of(2024, 1, 10)),
                    new Employee(13, "Meera", "Marketing", "Content Specialist", 60000, 28, "Mumbai", true, LocalDate.of(2021, 6, 25)),
                    new Employee(14, "Deepak", "Finance", "Accountant", 70000, 30, "Hyderabad", false, LocalDate.of(2019, 3, 8)),
                    new Employee(15, "Kavita", "IT", "Senior Developer", 130000, 35, "Pune", true, LocalDate.of(2016, 8, 19)),

                    new Employee(16, "Manish", "Sales", "Sales Executive", 58000, 27, "Bangalore", true, LocalDate.of(2022, 4, 11)),
                    new Employee(17, "Riya", "HR", "HR Manager", 100000, 37, "Delhi", true, LocalDate.of(2015, 7, 30)),
                    new Employee(18, "Nikhil", "IT", "Software Engineer", 85000, 29, "Chennai", true, LocalDate.of(2020, 10, 5)),
                    new Employee(19, "Swati", "Finance", "Financial Analyst", 95000, 32, "Mumbai", true, LocalDate.of(2018, 12, 17)),
                    new Employee(20, "Ajay", "Marketing", "Marketing Executive", 52000, 26, "Pune", false, LocalDate.of(2022, 9, 21)),

                    new Employee(21, "Varun", "IT", "Architect", 180000, 40, "Bangalore", true, LocalDate.of(2013, 2, 14)),
                    new Employee(22, "Nisha", "Sales", "Sales Executive", 62000, 28, "Hyderabad", true, LocalDate.of(2021, 11, 3)),
                    new Employee(23, "Gaurav", "Finance", "Finance Manager", 140000, 39, "Delhi", true, LocalDate.of(2014, 6, 7)),
                    new Employee(24, "Divya", "HR", "HR Executive", 55000, 27, "Chennai", true, LocalDate.of(2022, 3, 12)),
                    new Employee(25, "Akash", "IT", "Junior Developer", 48000, 24, "Mumbai", true, LocalDate.of(2023, 8, 1)),

                    new Employee(26, "Simran", "Marketing", "Marketing Manager", 105000, 33, "Bangalore", true, LocalDate.of(2017, 10, 23)),
                    new Employee(27, "Mohit", "IT", "Senior Developer", 125000, 34, "Hyderabad", false, LocalDate.of(2016, 1, 18)),
                    new Employee(28, "Isha", "Finance", "Accountant", 68000, 28, "Pune", true, LocalDate.of(2021, 5, 9)),
                    new Employee(29, "Rakesh", "Sales", "Sales Manager", 115000, 36, "Mumbai", true, LocalDate.of(2015, 9, 27)),
                    new Employee(30, "Tanya", "IT", "Software Engineer", 78000, 27, "Delhi", true, LocalDate.of(2021, 12, 6)),

                    new Employee(31, "Abhishek", "HR", "HR Executive", 58000, 29, "Bangalore", true, LocalDate.of(2020, 4, 15)),
                    new Employee(32, "Komal", "Marketing", "Content Specialist", 62000, 30, "Chennai", true, LocalDate.of(2019, 7, 20)),
                    new Employee(33, "Yash", "IT", "Tech Lead", 155000, 37, "Pune", true, LocalDate.of(2014, 11, 11)),
                    new Employee(34, "Preeti", "Finance", "Financial Analyst", 88000, 31, "Hyderabad", false, LocalDate.of(2018, 2, 28)),
                    new Employee(35, "Sahil", "Sales", "Sales Executive", 57000, 25, "Delhi", true, LocalDate.of(2023, 4, 3)),

                    new Employee(36, "Ayesha", "IT", "Software Engineer", 82000, 29, "Bangalore", true, LocalDate.of(2020, 6, 16)),
                    new Employee(37, "Harish", "Finance", "Finance Manager", 135000, 41, "Mumbai", true, LocalDate.of(2012, 8, 24)),
                    new Employee(38, "Mansi", "HR", "HR Manager", 92000, 34, "Pune", false, LocalDate.of(2017, 3, 19)),
                    new Employee(39, "Kunal", "IT", "Junior Developer", 46000, 24, "Chennai", true, LocalDate.of(2024, 2, 12)),
                    new Employee(40, "Shreya", "Marketing", "Marketing Executive", 54000, 26, "Hyderabad", true, LocalDate.of(2022, 7, 7)),

                    new Employee(41, "Tarun", "Sales", "Sales Executive", 60000, 28, "Bangalore", true, LocalDate.of(2021, 9, 13)),
                    new Employee(42, "Nandini", "IT", "Architect", 190000, 42, "Mumbai", true, LocalDate.of(2011, 5, 5)),
                    new Employee(43, "Pankaj", "Finance", "Accountant", 72000, 30, "Delhi", true, LocalDate.of(2020, 1, 22)),
                    new Employee(44, "Swati", "HR", "HR Executive", 53000, 26, "Chennai", true, LocalDate.of(2023, 6, 14)),
                    new Employee(45, "Dev", "IT", "Senior Developer", 128000, 33, "Bangalore", true, LocalDate.of(2017, 12, 4)),

                    new Employee(46, "Ritu", "Marketing", "Marketing Manager", 98000, 35, "Pune", true, LocalDate.of(2016, 5, 17)),
                    new Employee(47, "Naveen", "Sales", "Sales Manager", 120000, 38, "Hyderabad", true, LocalDate.of(2014, 9, 8)),
                    new Employee(48, "Bhavna", "Finance", "Financial Analyst", 92000, 32, "Bangalore", true, LocalDate.of(2019, 11, 26)),
                    new Employee(49, "Chirag", "IT", "Software Engineer", 79000, 28, "Delhi", false, LocalDate.of(2021, 2, 15)),
                    new Employee(50, "Ananya", "Marketing", "Content Specialist", 65000, 29, "Mumbai", true, LocalDate.of(2020, 8, 30))
            );
        }
    }

