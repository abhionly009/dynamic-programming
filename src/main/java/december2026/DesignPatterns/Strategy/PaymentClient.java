package main.java.december2026.DesignPatterns.Strategy;

public class PaymentClient {

    private final Payment payment;

    public PaymentClient(Payment payment) {
        this.payment = payment;
    }

    public void makePayment(double amount){
        payment.pay(amount);
    }
}
