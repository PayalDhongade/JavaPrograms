public class VowelConsonantCounter {
    public static void main(String[] args) {
        String str="Payal Vijay";
       String lovercasestr= str.toLowerCase();

        int vowels = 0;
        int  consonants = 0;

        for (int i = 0; i < lovercasestr.length(); i++) {
            char ch = lovercasestr.charAt(i);
            
            // Check if the character is a letter first
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        
    }
}