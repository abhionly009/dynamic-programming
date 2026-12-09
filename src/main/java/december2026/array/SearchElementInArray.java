package main.java.december2026.array;

public class SearchElementInArray {

    public static void searchElement(int element, int [] arr){
        boolean isFound = false;
        for (int i =0;i<arr.length;i++){
            if (arr[i] == element){
                isFound = true;
                break;
            }
        }
        System.out.println("Searched element "+  element + " is present in array " + isFound);
    }

    public static void main(String[] args) {

        int [] arr = {11,20,13,2,7,25};
        searchElement(3,arr);
    }
}
