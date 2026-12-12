import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("       RECURSIVE STRING UTILITIES");
        System.out.println("====================================");

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        System.out.println("\n----------- RESULTS ----------------");

        System.out.println("Original String : " + input);

        String reversed =
                RecursiveStringUtils.reverse(input);

        System.out.println("Reversed String : " + reversed);

        boolean palindrome =
                RecursiveStringUtils.isPalindrome(input);

        if (palindrome) {
            System.out.println("Palindrome      : Yes");
        } else {
            System.out.println("Palindrome      : No");
        }

        int vowels =
                RecursiveStringUtils.countVowels(input);

        System.out.println("Vowel Count     : " + vowels);

        System.out.println("====================================");

        sc.close();
    }
}