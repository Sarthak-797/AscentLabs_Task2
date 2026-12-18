import java.util.Scanner;

public class TextToolkit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TEXT TOOLKIT =====");
        System.out.print("Enter a sentence: ");

        String sentence = sc.nextLine();

        //  Reverse the sentence
        String reversed = new StringBuilder(sentence)
                            .reverse()
                            .toString();

        //  Check palindrome
        String cleaned = sentence.replaceAll("[^a-zA-Z0-9]", "")
                            .toLowerCase();

        String reverseCleaned = new StringBuilder(cleaned)
                                    .reverse()
                                    .toString();

        boolean isPalindrome = cleaned.equals(reverseCleaned);

        //  Count vowels
        int vowelCount = 0;

        for (int i = 0; i < sentence.length(); i++) {

            char ch = Character.toLowerCase(sentence.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {

                vowelCount++;
            }
        }

        //  Find the longest word
        String[] words = sentence.trim().split("\\s+");

        String longestWord = "";

        for (String word : words) {

            String cleanedWord = word.replaceAll(
                "[^a-zA-Z0-9]", ""
            );

            if (cleanedWord.length() > longestWord.length()) {
                longestWord = cleanedWord;
            }
        }

        // Display all results
        System.out.println("\n===== TEXT ANALYSIS RESULTS =====");

        System.out.println("Reversed Sentence: " + reversed);

        if (isPalindrome) {
            System.out.println("Palindrome: Yes");
        } else {
            System.out.println("Palindrome: No");
        }

        System.out.println("Vowel Count: " + vowelCount);

        System.out.println("Longest Word: " + longestWord);

        sc.close();
    }
}
