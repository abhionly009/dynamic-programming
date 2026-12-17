package main.java.december2026.number;

public class FindAllFactorsOfANumber {



    public static void findFactors(int data){

        if (data<=0){
            System.out.println("Not a positive number");
            return;
        }
        for (int i =1;i<=data/i;i++){

            if (data%i==0){
                System.out.print( i+" ");
            }

            if (i != data/i ){
                System.out.print((data/i) +" ");
            }
        }


    }

    public static void main(String[] args) {

       findFactors(12);

    }
}
