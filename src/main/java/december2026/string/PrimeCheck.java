package main.java.december2026.string;

public class PrimeCheck {

    public static boolean isPrime(int data){
        if (data<2){
            return false;
        }

        for(int i= 2;i<=data/2;i++){
            if (data%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        System.out.println(isPrime(7));

    }

}
