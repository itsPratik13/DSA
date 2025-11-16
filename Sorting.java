public class Sorting {

    // Selection Sort (O(n^2) for best, worst, average)
    public void SelectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int mini = i;
            for (int j = i + 1; j < n; j++) {  // Corrected to include the last element
                if (arr[j] < arr[mini]) {
                    mini = j;
                }
            }
            swap(arr, i, mini);
        }
    }

    // Bubble Sort (Worst case: O(n^2) Best case: O(n))
    public void BubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {  // Outer loop from 0 to n-1
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {  // Corrected inner loop to reduce the comparisons
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;  // Early exit if no swaps are made, the array is already sorted
            }
        }
    }

    public void InsertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            // Shift elements of arr[0..i-1] that are greater than key, to one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public void MergeSort(int[] arr, int low, int high) {
        // Base case: when the array has one element or is empty
        if (low < high) {
            int mid = low + (high - low) / 2; // Correct mid calculation

            // Recursively sort the first half
            MergeSort(arr, low, mid);

            // Recursively sort the second half
            MergeSort(arr, mid + 1, high);

            // Merge the sorted halves
            Merge(arr, low, mid, high);
        }
    }

    public void Merge(int[] arr, int low, int mid, int high) {
        // Create a temporary array to hold the merged result
        int[] temp = new int[high - low + 1];

        int i = low, j = mid + 1, k = 0;

        // Compare elements from both halves and merge into temp
        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // Copy any remaining elements from the left half (if any)
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy any remaining elements from the right half (if any)
        while (j <= high) {
            temp[k++] = arr[j++];
        }

        // Copy the merged array back into the original array
        System.arraycopy(temp, 0, arr, low, temp.length);
    }

    // Swap two elements in the array
    public void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        Sorting obj = new Sorting();
        int[] arr = {9, 2, 45, 8, 3, 12};
        int[] arr2 = {1, 2, 3, 4, 5};

        // Perform Merge Sort
        obj.MergeSort(arr, 0, arr.length - 1);

        // Print the sorted array
        System.out.println("Sorted Array (Merge Sort):");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
 