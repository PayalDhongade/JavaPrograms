public class SecondLargestElement1 {
    public static void main(String[] args) {

        // Declare and initialize an array
        int arr[] = {5, 8, 2, 10, 3, 7};

        // Initialize variables for largest and second largest elements
        int max = Integer.MIN_VALUE;        // To store the largest number
        int secondmax = Integer.MIN_VALUE;  // To store the second largest number

        // Step 1: Find the largest element in the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {   // If the current element is greater than max
                max = arr[i];     // Update max
            }
        }

        // Step 2: Replace the largest element with a very small value
        // so that we can find the second largest next
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == max) {   // Find where the largest element is
                arr[i] = Integer.MIN_VALUE;  // Replace it with the smallest possible number
            }
        }

        // Step 3: Find the second largest element
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > secondmax) {  // Compare each element with secondmax
                secondmax = arr[i];    // Update secondmax if current element is larger
            }
        }

        // Step 4: Display the result
        System.out.println("Second Largest Element is: " + secondmax);
    }
}
