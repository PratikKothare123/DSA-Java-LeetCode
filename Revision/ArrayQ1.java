package Revision;


public class ArrayQ1 {

    public static int secondLargest(int[] arr) {
        // Write your logic here
        if(arr==null || arr.length<2){
            return -1;
        }
        int large = Integer.MIN_VALUE;
        int slarge = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>large){
                slarge=large;
                large = arr[i];
            }else if(arr[i]>slarge && arr[i]!=large){
                slarge=arr[i];
            }
        }

        return (slarge == Integer.MIN_VALUE) ? -1 : slarge;
    }

    public static void main(String[] args) {

        int[] arr = {10, 30, 20};

        System.out.println(secondLargest(arr));
    }
}
