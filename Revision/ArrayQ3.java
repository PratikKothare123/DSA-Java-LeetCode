package Revision;

public class ArrayQ3 {

    public static int missingNumber(int[] arr) {

        int n = arr.length+1;
        int sum = n*(arr.length+2)/2;
        System.out.println(n);
        int s=0;
        for(int i=0;i<arr.length;i++){
            s=s+arr[i];
        }
        return sum-s;
       
    }

    public static void main(String[] args) {

        int[] arr = {1};

        System.out.println("Missing Number: " + missingNumber(arr));
    }
}