public class ReverseString {
    public static void main(String[] args) {

        String str = "Hello";   // Original string
        String str2 = "";       // Empty string to store the reversed result

        // Loop through the original string from the end to the beginning
        for (int i = str.length() - 1; i >= 0; i--) {  // Start from last index (length-1) to 0
            str2 += str.charAt(i);  // Append each character to str2
        }

        // Print the reversed string
        System.out.println("Reversed String: " + str2);
    }
}
