/* Search in Rotated Sorted Array
 * input : sorted, rotated array with distinct numbers(in ascending order) It is rotated at a pivot point. Find the index of given element.
 *  4 5 6 7 0 1 2 , target : 0 , output : 4
 */

public class RotatedSortedArr {
    public static int searchTarget(int arr[], int target) {
        int si = 0;
        int ei = arr.length - 1;
        while (si <= ei) {
            int mid = si + (ei -si)/2;
            if (arr[mid] == target) {
                return mid;     
            }

            if (arr[si] <= arr[mid]) {
                if (arr[si] <= target && arr[mid] >= target) {
                    ei = mid - 1;
                }else {
                    si = mid + 1;
                }
            }else {
                if (arr[ei] >= target && arr[mid] <= target) {
                    si = mid + 1;
                }else {
                    ei = mid - 1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {4, 5, 6, 7, 0, 1, 2};
        int target = 2;
        System.out.println("target " + target + ", found at index: " + searchTarget(arr, target));
    }
}
