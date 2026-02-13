import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Change case and reverse
        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        // Change case
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        // Reverse string
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        System.out.println("Reversed String: " + reversed);

        // 2. Compare two strings
        System.out.print("\nEnter second string for comparison: ");
        String str2 = sc.nextLine();

        int diff = str.compareTo(str2);
        System.out.println("Difference between ASCII values: " + diff);

        // 3. Insert one string into another
        System.out.print("\nEnter string to insert: ");
        String insert = sc.nextLine();

        String newString = str + " " + insert;
        System.out.println("After insertion: " + newString);

        // 4. Check character present or not
        System.out.print("\nEnter a character to search: ");
        char ch = sc.next().charAt(0);

        int position = str.indexOf(ch);

        if (position != -1)
            System.out.println("Character found at position: " + (position + 1));
        else
            System.out.println("Character not present");

        sc.nextLine(); // clear buffer

        // 5. Palindrome check
        System.out.print("\nEnter string to check palindrome: ");
        String pal = sc.nextLine();

        String rev = "";
        for (int i = pal.length() - 1; i >= 0; i--) {
            rev += pal.charAt(i);
        }

        if (pal.equalsIgnoreCase(rev))
            System.out.println("Entered string is palindrome");
        else
            System.out.println("Entered string is not palindrome");

        // 6. Count words, vowels, consonants
        System.out.print("\nEnter a sentence: ");
        String sentence = sc.nextLine();

        int words = sentence.trim().split("\\s+").length;
        int vowels = 0, consonants = 0;

        sentence = sentence.toLowerCase();

        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);

            if (c >= 'a' && c <= 'z') {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("Number of words: " + words);
        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);

        sc.close();
    }
}
