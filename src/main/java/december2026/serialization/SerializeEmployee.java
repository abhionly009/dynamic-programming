package main.java.december2026.serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializeEmployee {


    // comment all of these for testing deserialization once changed anything inside Employee class
    public static void main(String[] args) {

        Employee employee = new Employee(102,"Abhinandan",275000,"IT","ioujk");

        try (
            ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream("employee.ser"))){

            oos.writeObject(employee);
            System.out.println("Employee object serialized successfully ");
        }catch (IOException e){
            e.printStackTrace();
        }

    }
}
