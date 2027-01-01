import java.util.Scanner;

class BubbleSort {
    public void bubbleSort(int[] arr) {
        boolean isSort;
        for (int i = 0; i < arr.length - 1; i++) {
            isSort = true;
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    isSort = false;
                }
            }
            if (isSort) {
                break;
            }
        }
    }
}


class BinarySearch{
    public int binarySearch(int[] arr , int target){
        int low = 0;
        int high = arr.length - 1;
        while (low <= high){
            int mid = low + (high - low) / 2;
            if (arr[mid] == target){

                return mid;
            }
            if (arr[mid] < target){
                low = mid+1;
            }
            if (arr[mid]> target){
                high = mid - 1;
            }
        }
        return -1;
    }
}


public class UncleJohny {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int j = 0; j < arr.length; j++) {
                arr[j] = sc.nextInt();
            }
            int k = sc.nextInt();
            int target = arr[k -1];

            BubbleSort bs = new BubbleSort();
            bs.bubbleSort(arr);

            BinarySearch BiS = new BinarySearch();
            System.out.println(BiS.binarySearch(arr, target) + 1);
        }
    }
}
