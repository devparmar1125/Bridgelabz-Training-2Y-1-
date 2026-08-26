package Logical_Problem;

import java.util.ArrayList;
import java.util.Arrays;

public class LearningArrayList {
    public static void main(String...args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0, 11);
        list.add(1, 12);
        list.add(2, 13);
        list.add(3, 14);
        list.add(4, 15);
        int[] arr = new int[list.size()];
        for(int i = 0; i < arr.length; i++){
            arr[i] = list.get(i);
        }
        System.out.print(Arrays.toString(arr));


    }

}
