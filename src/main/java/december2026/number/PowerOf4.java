package main.java.december2026.number;

public class PowerOf4 {

    public static boolean isPowerOf4(int n){

        while (n %4 ==0){
            n/=4;
        }
        return n ==1;
    }

    public static void main(String[] args) {
        System.out.println(isPowerOf4(1));
    }

}
