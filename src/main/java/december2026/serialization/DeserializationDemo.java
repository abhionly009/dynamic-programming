package main.java.december2026.serialization;

import java.io.*;

public class DeserializationDemo {

    public static void main(String[] args) {

        try(ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("employee.ser")
        )){
           Employee desEmployee = (Employee) ois.readObject();

            System.out.println(desEmployee);
        }catch (IOException e){
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
