public class AllzerotoEnd {
    public static void main(String[] args) {
        int arr[] = {0, 2, 0, 4, 10, 0, 5};

        int index = 0;  // Index pointer to track the position for placing non-zero elements

        // Loop through the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {   // If the current element is not zero
                arr[index] = arr[i];  // Move the non-zero element to the current index position
                index++;  // Increment index to track the next available position
            }
        }

        // After placing all non-zero elements, fill the remaining positions with zeros
        for (int i = index; i < arr.length; i++) {
            arr[i] = 0;  // Store zero in the remaining array positions
        }

        // Print the final array
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");  // Print each element of the array
        }
    }
}
