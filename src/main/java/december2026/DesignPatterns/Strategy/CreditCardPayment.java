package main.java.december2026.DesignPatterns.Strategy;

public class CreditCardPayment  implements Payment{

    @Override
    public void pay(double amount) {
        System.out.println("Paying amount "+ amount +" using Credit Card");
    }
}
