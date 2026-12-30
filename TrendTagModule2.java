import java.util.*;

public class TrendTagModule2 {

    // Recursive Sum - O(n)
    static int total(int[] values, int index) {

        if (index == values.length) {
            return 0;
        }

        return values[index] + total(values, index + 1);
    }

    // Recursive Palindrome Checking - O(n)
    static boolean isPalindrome(String value,
                                int left, int right) {

        if (left >= right) {
            return true;
        }

        if (value.charAt(left) != value.charAt(right)) {
            return false;
        }

        return isPalindrome(value, left + 1, right - 1);
    }

    // Generate Subsets using Backtracking - O(2^n)
    static void subsets(String[] tags, int index,
                        List<String> picked,
                        List<List<String>> result) {

        if (index == tags.length) {
            result.add(new ArrayList<>(picked));
            return;
        }

        // Exclude current hashtag
        subsets(tags, index + 1, picked, result);

        // Include current hashtag
        picked.add(tags[index]);

        subsets(tags, index + 1, picked, result);

        // Backtracking
        picked.remove(picked.size() - 1);
    }

    // Fibonacci with Memoization - O(n)
    static long fib(int n, long[] memo) {

        if (n <= 1) {
            return n;
        }

        if (memo[n] != 0) {
            return memo[n];
        }

        memo[n] = fib(n - 1, memo)
                + fib(n - 2, memo);

        return memo[n];
    }

    // Recursive Factorial
    static long factorial(int n) {

        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TRENDTAG MODULE 2 =====");
        System.out.println("Recursion and Recursive Thinking");

        System.out.println("Enter number of hashtags:");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Enter a positive number.");
            sc.close();
            return;
        }

        String[] tags = new String[n];

        System.out.println("Enter hashtags:");

        for (int i = 0; i < n; i++) {
            tags[i] = sc.nextLine().trim();
        }

        // Recursive Sum
        int[] counts = new int[n];

        for (int i = 0; i < n; i++) {
            counts[i] = i + 1;
        }

        System.out.println("\n--- Recursive Sum ---");

        System.out.println("Sum of counts: "
                + total(counts, 0));

        // Palindrome
        System.out.println("\n--- Palindrome Checking ---");

        System.out.print("Enter a word: ");
        String word = sc.nextLine();

        System.out.println("Palindrome: "
                + isPalindrome(word, 0, word.length() - 1));

        // Subsets
        System.out.println("\n--- Hashtag Subsets ---");

        List<List<String>> result = new ArrayList<>();

        subsets(tags, 0, new ArrayList<>(), result);

        System.out.println("Total subsets: " + result.size());

        for (List<String> group : result) {
            System.out.println(group);
        }

        // Fibonacci
        System.out.println("\n--- Fibonacci ---");

        System.out.print("Enter Fibonacci position: ");
        int num = sc.nextInt();

        if (num < 0 || num > 90) {
            System.out.println("Enter a number from 0 to 90.");
        } else {
            long[] memo = new long[num + 1];

            System.out.println("Fibonacci: "
                    + fib(num, memo));
        }

        // Factorial
        System.out.println("\n--- Factorial ---");

        System.out.print("Enter number for factorial: ");
        int fact = sc.nextInt();

        if (fact < 0 || fact > 20) {
            System.out.println("Enter a number from 0 to 20.");
        } else {
            System.out.println("Factorial: "
                    + factorial(fact));
        }

        System.out.println("\n--- Complexity Analysis ---");

        System.out.println("Recursive Sum: O(n)");
        System.out.println("Palindrome: O(n)");
        System.out.println("Subset Generation: O(2^n) outputs");
        System.out.println("Fibonacci Memoization: O(n)");
        System.out.println("Factorial: O(n)");

        System.out.println("\nModule 2 Completed!");

        sc.close();
    }
}