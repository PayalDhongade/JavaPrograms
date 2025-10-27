public class StringRotationOfAnotherString {
    public static void main(String[] args) {

        String str = "waterbottle";       // Original string
        String target = "erbottlewat";    // String to check if it is a rotation of the original

        // Step 1: Check if lengths are equal
        if (str.length() != target.length()) {  
            // If lengths are different, target cannot be a rotation
            System.out.println("No");
        } else {
            // Step 2: Concatenate the original string with itself
            // Any rotation of str will appear as a substring in str+str
            String sum = str + str;

            // Step 3: Check if target exists in the concatenated string
            if (sum.contains(target)) {
                System.out.println("Yes");  // Target is a rotation of str
            } else {
                System.out.println("No");   // Target is not a rotation
            }
        }
    }
}
