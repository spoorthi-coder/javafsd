public class PalindromeSuperSimple {
    public static void main(String[] args) {
        String word = "radar";
        String reversedWord = "";

        // 1. Build the word backward letter by letter
        for (int i = word.length() - 1; i >= 0; i--) {
            reversedWord = reversedWord + word.charAt(i);
        }

        // 2. Check if the original word and the reversed word are the same
        if (word.equals(reversedWord)) {
            System.out.println("Yes, it is a palindrome!");
        } else {
            System.out.println("No, it is not a palindrome.");
        }
    }
}
