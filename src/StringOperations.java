import java.util.*;

public class StringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

             System.out.print("Enter a String: ");
        String str = sc.nextLine();

        String changedCase = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLowerCase(ch)) {
                changedCase += Character.toUpperCase(ch);
            } else {
                changedCase += Character.toLowerCase(ch);
            }
        }
        System.out.println("The string after changing the case is " + changedCase);


        String reverse1 = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse1 += str.charAt(i);
        }
        System.out.println("The string after reversing (without function) is " + reverse1);


        String reverse2 = new StringBuilder(str).reverse().toString();
        System.out.println("The string after reversing (using function) is " + reverse2);


        System.out.print("\nEnter the second string for comparison: ");
        String str2 = sc.nextLine();

        int diff = Math.abs(str.compareTo(str2));
        System.out.println("The difference between ASCII value is " + diff);


        System.out.print("\nEnter the string to be inserted into first string: ");
        String insertStr = sc.nextLine();

        String resultInsert = str + " " + insertStr;
        System.out.println("The string after insertion is: " + resultInsert);


        System.out.println("\nUppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        System.out.print("\nEnter a character to search: ");
        char searchChar = sc.next().charAt(0);

        int position = str.indexOf(searchChar);
        if (position != -1) {
            System.out.println("Position of entered character: " + position);
        } else {
            System.out.println("Entered character is not present");
        }

        sc.nextLine();


        System.out.print("\nEnter a String to check palindrome: ");
        String palStr = sc.nextLine();

        String revPal = new StringBuilder(palStr).reverse().toString();
        if (palStr.equalsIgnoreCase(revPal)) {
            System.out.println("Entered string is palindrome");
        } else {
            System.out.println("Entered string is not a palindrome");
        }

        System.out.print("\nEnter a String for counting: ");
        String countStr = sc.nextLine();

        int words = countStr.trim().split("\\s+").length;
        int vowels = 0, consonants = 0;

        for (int i = 0; i < countStr.length(); i++) {
            char ch = Character.toLowerCase(countStr.charAt(i));

            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("No. of words: " + words);
        System.out.println("No. of vowels: " + vowels);
        System.out.println("No. of consonants: " + consonants);

        sc.close();
    }
}