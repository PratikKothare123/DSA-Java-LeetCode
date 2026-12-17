package Revision;


import java.util.Arrays;

public class ArrayQ2 {

    public static void moveZeros(int[] arr) {

        // InsertPos keeps track of where the next non-zero element should go, while i scans through the entire array.
        int insertPos = 0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                  if (i != insertPos) {
                    int temp = arr[insertPos];
                    arr[insertPos] = arr[i];
                    arr[i] = temp;
                }
                insertPos++;
            }
        }

    }

    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 3, 12};

        moveZeros(arr);

        System.out.println(Arrays.toString(arr));
    }
}

