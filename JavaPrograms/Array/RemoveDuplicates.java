public class RemoveDuplicates {
    public static void main(String[] args) {

        // Initialize an array with duplicate elements
        int arr[] = {1, 1, 1, 2, 3, 3, 4, 4, 5, 5, 5};

        // Check if the array is empty
        if (arr.length == 0) {
            System.out.println("Array is Empty");  // If the array is empty, print a message and stop execution
            return;
        }

        int x = 0;  // Pointer to track position for storing unique elements

        // Loop starts from index 1 because the first element is always unique
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[x]) {  // Compare current element with the last unique element
                x++;                 // Move to the next position
                arr[x] = arr[i];     // Store the new unique element
            }
        }

        int uniqueCount = x + 1;  // Total number of unique elements

        // Print only the unique elements from the array
        System.out.println("Unique elements in the array:");
        for (int i = 0; i < uniqueCount; i++) {
            System.out.println(arr[i] + " ");
        }
    }
}
