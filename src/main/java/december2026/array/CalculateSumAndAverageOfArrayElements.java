package main.java.december2026.array;

public class CalculateSumAndAverageOfArrayElements {

    public static int calculateSum(int [] arr){
        int sum =0;

        for (int i =0;i<arr.length;i++){
            sum += arr[i];
        }
        return sum;
    }

    public static double calculateAverage(int [] arr){
        double average = calculateSum(arr);
       return average/arr.length;
    }
    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,24};

        int sumOfArray =  calculateSum(arr);
        double averageOfArray = calculateAverage(arr);

        System.out.println("Sum of array is " +sumOfArray);
        System.out.println("Average of array is " +averageOfArray);
    }
}
