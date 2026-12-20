package main.java.december2026.stream;

import java.time.LocalDate;

public record Employee(

        int id,
        String name,
        String department,
        String designation,
        double salary,
        int age,
        String city,
        boolean active,
        LocalDate joiningDate
) {
}
