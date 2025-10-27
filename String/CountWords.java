public class CountWords {
    public static void main(String args[]) {

        String str = " My Name is Payal Dhongade ";  // Input string with extra spaces
        int count = 1;  // Initialize word count as 1 because the last word may not have a space after it

        // Step 1: Remove leading and trailing spaces
        String str2 = str.trim();  

        // Step 2: Traverse the string to count words
        for (int i = 0; i < str2.length(); i++) {
            char ch = str2.charAt(i);  // Get character at index i

            // Step 3: Check for spaces between words
            if ((ch == ' ') && (i + 1 < str2.length() && str2.charAt(i + 1) != ' ')) {
                // If current character is space and the next character is not space
                count++;  // Increment word count
            }
        }

        // Step 4: Print total number of words
        System.out.println("Words: " + count);
    }
}
