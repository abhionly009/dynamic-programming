package main.java.december2026.number;
import java.util.Set;
import java.util.TreeSet;

public class PrintAllPrimeNumber {

    public static boolean IsPrimeNumber(int number){

        if (number<=1){
            return false;
        }
        for (int i=2;i*i<=number;i++){
            if (number%i==0){
               return false;
            }
        }
        return true;

    }

    public static void printPrime(int n){

        Set<Integer> primeNumber = new TreeSet<>();
        for (int i=2;i<=n;i++){
            if(IsPrimeNumber(i)){
                primeNumber.add(i);
            }
        }

        System.out.println(primeNumber.size());
        System.out.println(primeNumber);

    }

    public static void main(String[] args) {

        printPrime(2027);

    }
}
