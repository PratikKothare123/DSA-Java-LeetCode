package Revision;

public class ArrayQ4 {

    public static int findDuplicate(int[] arr) {

        // Write your logic here
int slow = arr[0];
        int fast = arr[0];

        // Step 1: detect cycle
        do {
            slow = arr[slow];
            fast = arr[arr[fast]];
        } while (slow != fast);

        // Step 2: find duplicate
        slow = arr[0];
        while (slow != fast) {
            slow = arr[slow];
            fast = arr[fast];
        }

        return slow;
    }

    public static void main(String[] args) {

        int[] arr = {1,3,4,2,2};

        System.out.println("Duplicate: " + findDuplicate(arr));

        // System.out.println("");
    }
}
