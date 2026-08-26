package Logical_Problem;

import java.util.Scanner;

public class LargestElement {

    public static int secondSmallestElement(int arr[], int min){
        int secondMin = Integer.MAX_VALUE;
        for(int a : arr){
            if(secondMin > a && a != min){
                secondMin = a;
            }
        }
        return secondMin;
    }

    public static int secondLargestElement(int arr[], int max){
        int secondMax = Integer.MIN_VALUE;
        for(int i : arr){
            if(i > secondMax && i != max){
                secondMax = i;
            }
        }
        return secondMax;
    }

    public static int smallestElement(int arr[]){
        int min = Integer.MAX_VALUE;
        for(int a : arr){
            if(min > a){
                min = a;
            }
        }
        return min;
    }

    public static int largestElement(int arr[]){
        int max = Integer.MIN_VALUE;
        for (int j : arr) {
            if (max < j) {
                max = j;
            }
        }
        return max;
    }

    public static void main(String...args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.print("Enter all the elements of the array: ");

        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }

        //for largest Element
        int maxElement = largestElement(arr);
        System.out.print("Largest element: " + maxElement);

        if(arr.length < 2){
            System.out.print("Array does not have smallest value.");
        }

        //for smallest Element
        int minElement = smallestElement(arr);
        System.out.print("\nSmallest element: " + minElement);

        // for second largest Element
        int secondMaxElement = secondLargestElement(arr, maxElement);
        System.out.print("\nSecond largest element: " + secondMaxElement);

        //for second smallest Element
        int secondMinElement  = secondSmallestElement(arr, minElement);
        System.out.print("\nSecond smallest element: " + secondMinElement);




    sc.close();
    }

}
