public class ReverseArray {
    public static void main(String[] args) {

        // Declare and initialize an array
        int arr[] = {1, 2, 3, 4, 5};

        int n = arr.length;     // Store the length of the array
        int arr2[] = new int[n]; // Create a new array to store reversed elements
        int j = 0;              // Index variable for the new array

        System.out.println("Reversed Array");

        // Loop through the original array in reverse order
        for (int i = n - 1; i >= 0; i--) {
            arr2[j] = arr[i];  // Copy elements from end of original array to new array
            j++;               // Move to next position in new array
        }

        // Print the reversed array
        for (int i = 0; i < n; i++) {
            System.out.println(arr2[i]);  // Display each element of the reversed array
        }
    }
}
