public class EvenoddCount {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8};  // Initialize an array with numbers

        int even = 0;  // Variable to count even numbers
        int odd = 0;   // Variable to count odd numbers

        // Loop through each element of the array
        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] % 2 == 0) {   // Check if the number is even
                even++;  // Increment even count
            } else {     // If the number is not even, it is odd
                odd++;   // Increment odd count
            }
        }

        // Print the total number of even and odd elements
        System.out.println("Even Numbers: " + even);
        System.out.println("Odd Numbers: " + odd);
    }
}
