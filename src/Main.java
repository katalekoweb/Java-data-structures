import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int nums[] = {5,7,9,11,13,14,15,16,17,18,19,20};
        int[] nums2 = new int[160];

        int target = 900;
        int left = 0;
        int right = nums.length - 1;

        int result1 = linearSearch(nums2, target);
        int result2 = binarySearch(nums2, target, left, right);

        if (result2 != -1) {
            System.out.println("Element found at Index : " + result1);
        } else {
            System.out.println("Element not found ");
        }

    }

    public static int linearSearch(int[] nums, int target) {
        int steps = 0;
        for (int i=0; i<nums.length;i++) {
            steps++;

            if (nums[i] == target) {
                System.out.println("Steps in linear search : " + steps);
                return i;
            }

        }

        System.out.println("Steps in linear search : " + steps);
        return -1;
    }

    public static int binarySearch(int[] nums, int target, int left, int right) {
        Arrays.sort(nums);

        int steps = 0;

        if (left <= right) {
            int mid = (left+right) / 2;

            if (nums[mid] == target) {
                System.out.println("Steps in binary search : " + steps);
                return mid;
            }
            else if (nums[mid] < target) {
                return binarySearch(nums, target, mid + 1, right);
            } else {
                return binarySearch(nums, target, left, mid-1);
            }
        }

        /*
        while (left  <= right) {
            steps++;
            int mid = (left+right) / 2;

            if (nums[mid] == target) {
                System.out.println("Steps in binary search : " + steps);
                return mid;
            }
            else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
         */

        // System.out.println("Steps in binary search : " + steps);
        return -1;
    }
}