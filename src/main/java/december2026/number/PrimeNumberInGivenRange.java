package main.java.december2026.number;

public class PrimeNumberInGivenRange {

    public static boolean isPrime(int data){
        for(int i= 2;i<=data/2;i++){
            if (data%i==0){
                return false;
            }
        }
        return true;
    }


    public static void printPrime(int start, int end){

        for (int i= start;i<=end;i++){

              if(isPrime(i)){
                  System.out.println(i +" ");
              }
        }

    }

    public static void main(String[] args) {

        printPrime(2,50);

    }

}
