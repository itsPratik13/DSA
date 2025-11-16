public class Bsearch {

    public int LowerBound(int[] arr, int target, int n) { // smallest index where arr[index]<target
        int low = 0;
        int high = n - 1;
        int ans = n;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public int UpperBound(int[] arr, int target, int n) { // smallest index where arr[index]>target
        int low = 0;
        int high = n - 1;
        int ans = n;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] > target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    // floor-> largest number in array <=x, ceiling-> smallest number in array >=x
    /*
     * smallest element=pivot
     * number of times array is rotated= index of smallest element +1
     */
    public int rotatedsearch(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Check if we've found the target
            if (nums[mid] == target) {
                return mid;
            }

            // Check if the left side is sorted
            if (nums[low] <= nums[mid]) {
                // Target is in the left part
                if (nums[low] <= target && target < nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            // Otherwise, the right side must be sorted
            else {
                // Target is in the right part
                if (nums[mid] < target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1; // Target not found
    }

    public static void main(String[] args) {

    }

}
