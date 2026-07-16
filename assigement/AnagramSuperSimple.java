public class AnagramSuperSimple {
    public static void main(String[] args) {
        String word1 = "listen";
        String word2 = "silent";

        // 1. If lengths are different, they cannot be anagrams
        if (word1.length() != word2.length()) {
            System.out.println("Not anagrams");
            return;
        }

        // 2. Go through each letter of word1
        for (int i = 0; i < word1.length(); i++) {
            char letter = word1.charAt(i);
 
            // Convert char to a String so we can use replaceFirst
            String letterAsString = String.valueOf(letter);
 
            // Remove the first matching letter found in word2
            word2 = word2.replaceFirst(letterAsString, "");
        }

        // 3. If word2 is empty, all letters matched perfectly!
        if (word2.isEmpty()) {
            System.out.println("Yes, they are anagrams!");
        } else {
            System.out.println("No, they are not anagrams.");
        }
    }
}
