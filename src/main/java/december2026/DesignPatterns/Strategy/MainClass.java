package main.java.december2026.DesignPatterns.Strategy;

public class MainClass {

    public static void main(String[] args) {

        PaymentClient paymentClient = new PaymentClient(new NetBankingPayment());

        paymentClient.makePayment(1234);
    }


}
