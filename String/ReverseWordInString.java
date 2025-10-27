public class ReverseWordInString {
    public static void main(String[] args) {

        String str = "I Love Programming";  // Original string
        int n = str.length();                // Length of the string

        // Step 1: Reverse the entire string
        String reversed = "";
        for (int i = n - 1; i >= 0; i--) {
            reversed += str.charAt(i);      // Append characters from end to start
        }
        str = reversed;  // Store reversed string back to original variable

        // Step 2: Initialize result string to store final output
        String ans = "";

        // Step 3: Traverse the reversed string to extract individual words
        for (int i = 0; i < n; i++) {
            String word = "";   // Store individual word

            // Extract characters until a space or end of string is reached
            while (i < n && str.charAt(i) != ' ') {
                word += str.charAt(i);
                i++;
            }

            // Step 4: Reverse each extracted word to correct its order
            String reverseWord = "";
            for (int j = word.length() - 1; j >= 0; j--) {
                reverseWord += word.charAt(j);
            }

            // Step 5: Append word to result string
            if (ans.isEmpty()) {
                ans = reverseWord;          // First word
            } else {
                ans += " " + reverseWord;   // Remaining words with space
            }
        }

        // Step 6: Print the final reversed words string
        System.out.println("Reversed words: " + ans);  // Output: "Programming Love I"
    }
}
