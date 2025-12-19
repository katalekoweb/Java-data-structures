
public class Demo {
    public static void main(String[] args) {
        // bubbleSort();
        // selectionSort();
        // insertionSort();

        // int[] nums = {2,3,6,85,3,4,7,1,3};

        // quickSort(nums, 0, nums.length - 1);
        // mergeSort(nums, 0 ,nums.length - 1);

        // Linked List

        /*
        LinkedList list = new LinkedList();
        list.insert(50);
        list.insert(10);
        list.insert(12);
        list.insertAtStart(5);
        list.insert(18);
        list.deleteAt(1);
        list.show();
         */

        Stack stack = new Stack();
        stack.push(15);
        stack.push(8);
        stack.push(10);
        stack.push(13);
        stack.push(19);
        stack.push(23);
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();


        System.out.println();
        System.out.println(stack.pop());
        stack.show();
        System.out.println("size is " + stack.size());
        System.out.println("Is empty : " + stack.isEmpty());
    }

    public static void bubbleSort () {
        int[] nums = {6,5,2,8,9,4};
        int size = nums.length;

        System.out.println("Before sorting");

        for (int num: nums) {
            System.out.print(num + " ");
        }

        int temp = 0;
        for (int i = 0;i<size; i++) {
            for (int j = 0; j < size - 1; j++) {
                if (nums[j] > nums[j+1]) {
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }

            /*
            System.out.println();
            for (int num: nums) {
                System.out.print(num + " ");
            }
             */
        }

        System.out.println();
        System.out.println("after sorting");
        for (int num: nums) {
            System.out.print(num + " ");
        }
    }

    public static void selectionSort () {

        int[] nums = {6,5,2,8,9,4};
        int size = nums.length;
        int minIndex = 0;
        int temp = 0;

        System.out.println("Before sorting");
        for (int num: nums) {
            System.out.print(num + " ");
        }

        for (int i = 0; i < size - 1; i++) {
            minIndex = i;
            for (int j = i + 1; j < size; j++) {
                if (nums[minIndex] > nums[j]) {
                    minIndex = j;
                }
            }

            temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;
        }


        System.out.println();
        System.out.println("after sorting");
        for (int num: nums) {
            System.out.print(num + " ");
        }
    }

    public static void insertionSort () {
        int[] nums = {6,5,2,8,9,4};
        for (int i = 1; i < nums.length; i++) {
            int key = nums[i];
            int j = i-1;

            while (j>=0 && nums[j] > key) {
                nums[j+1] = nums[j];
                j--;
            }

            nums[j+1] = key;
        }

        for (int num: nums) {
            System.out.println(num + " ");
        }
    }

    public static void quickSort (int[] arr, int low, int high) {

        if (low < high) {
            int pi = partition(arr,low,high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi+1, high);
        }

        for (int num: arr) {
            System.out.println(num + " ");
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;

        return i+1;
    }

    public static void mergeSort (int[] arr, int low, int high) {
        // divide and conquer

        if (low < high) {
            int mid = (low+high) / 2;

            mergeSort(arr, low, mid);
            mergeSort(arr, mid+1, high);

            merge(arr, low, mid, high);
        }

        System.out.println("After sorting...");
        for (int num: arr) {
            System.out.println(num + " ");
        }
    }

    private static void merge(int[] arr, int l, int mid, int r) {
        int n1 = mid - l + 1;
        int n2 = r - mid;

        int[] lArr = new int[n1];
        int[] rArr = new int[n2];

        for (int x = 0; x < n1; x++) {
            lArr[x] = arr[l+x];
        }

        for (int x = 0; x < n2; x++) {
            rArr[x] = arr[mid+1+x];
        }

        int i = 0;
        int j = 0;
        int k = 0;

        while (i<n1 && j<n2) {
            if (lArr[i] <= rArr[j]) {
                arr[k] = lArr[i];
                i++;
            } else {
                arr[k] = rArr[j];
                j++;
            }

            k++;
        }

        while (i<n1) {
            arr[k] = lArr[i];
            i++;
            k++;
        }

        while (j<n2) {
            arr[k] = lArr[j];
            j++;
            k++;
        }

    }
}
