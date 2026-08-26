package Logical_Problem;

import java.util.Scanner;

public class RemoveDuplicate {

    public static void display(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }


    public static void removeDuplicate(int arr[]){
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    arr[j] = -1;
                }
            }
        }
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

        System.out.print("Array with duplication: ");
        display(arr);
        removeDuplicate(arr);
        System.out.print("\nArray with no duplication: ");
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == -1){
                continue;
            }
            System.out.print(arr[i] + " ");
        }

    }

}
