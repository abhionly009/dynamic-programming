package main.java.december2026.DesignPatterns.Strategy;

public class UPIPayment implements Payment{

    @Override
    public void pay(double amount) {
        System.out.println("Paying amount "+ amount +" using UPI Payment");
    }
}
