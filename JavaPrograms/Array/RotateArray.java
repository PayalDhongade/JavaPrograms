public class RotateArray {
    public static void main(String args[]) {

        // Original array
        int arr[] = {1, 2, 3, 4, 5, 6, 7};

        int n = arr.length;   // Store the length of the array

        int k = 10;   // Number of times the array should be rotated to the right
        k = k % n;    // If k is greater than n, take the remainder to avoid extra rotations

        int arr2[] = new int[n];  // New array to store rotated elements
        int j = 0;                // Index pointer for the new array

        // Step 1: Copy the last 'k' elements from the original array to the beginning of the new array
        for (int i = n - k; i < n; i++) {
            arr2[j] = arr[i];
            j++;
        }

        // Step 2: Copy the remaining elements from the start of the original array
        for (int i = 0; i < n - k; i++) {
            arr2[j] = arr[i];
            j++;
        }

        // Step 3: Print the rotated array
        System.out.println("Array after rotation:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr2[i]);
        }
    }
}
