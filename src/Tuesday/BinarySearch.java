package Tuesday;

public class BinarySearch {
    static void main() {
        int arr[] = {2, 4, 8, 16, 32, 64, 128, 256};
        int target = 8;
        int search = search(arr, target);
        System.out.println("Target on index: " + search);
    }
    static int search(int [] arr, int target) {
        int first = 0;
        int last = arr.length-1;

        while (first <= last) {
            int mid = first + (last - first)/2;
            if (target < arr[mid]) {
                last = mid-1;
            }  else if (target > arr[mid]) {
                first = mid+1;
            } else  {
                return mid;
            }
        }

        return first;
    }
}
