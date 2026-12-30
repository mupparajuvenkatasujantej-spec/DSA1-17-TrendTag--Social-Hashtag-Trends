import java.util.*;

public class TrendTagModule3 {

    // Normalize Hashtags
    static String normalise(String tag) {

        String cleaned = tag.trim().toLowerCase(Locale.ROOT);

        if (cleaned.isEmpty()) {
            return "";
        }

        return cleaned.startsWith("#")
                ? cleaned : "#" + cleaned;
    }

    // Sliding Window - O(n)
    static int maxWindow(int[] values, int k) {

        if (k <= 0 || k > values.length) {
            throw new IllegalArgumentException(
                    "Invalid window size");
        }

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += values[i];
        }

        int best = sum;

        for (int i = k; i < values.length; i++) {

            sum += values[i] - values[i - k];

            best = Math.max(best, sum);
        }

        return best;
    }

    // Prefix Sum - O(n)
    static int[] buildPrefix(int[] values) {

        int[] prefix = new int[values.length + 1];

        for (int i = 0; i < values.length; i++) {

            prefix[i + 1] = prefix[i] + values[i];
        }

        return prefix;
    }

    // Range Sum Query - O(1)
    static int rangeSum(int[] prefix,
                        int left, int right) {

        if (left < 0 || right < left
                || right >= prefix.length - 1) {

            throw new IllegalArgumentException(
                    "Invalid range");
        }

        return prefix[right + 1] - prefix[left];
    }

    // Two Pointer Technique - O(n)
    // Input must be sorted
    static int[] pairWithSum(int[] values, int target) {

        int left = 0;
        int right = values.length - 1;

        while (left < right) {

            int sum = values[left] + values[right];

            if (sum == target) {
                return new int[]{values[left], values[right]};
            }

            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return null;
    }

    // Reverse String using Two Pointers
    static String reverse(String value) {

        char[] chars = value.toCharArray();

        int left = 0;
        int right = chars.length - 1;

        while (left < right) {

            char temp = chars[left];

            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }

        return new String(chars);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TRENDTAG MODULE 3 =====");
        System.out.println("Arrays, Strings and Core Patterns");

        // String Processing
        System.out.println("\n--- Hashtag Normalization ---");

        System.out.print("Enter a hashtag: ");
        String tag = sc.nextLine();

        System.out.println("Normalized hashtag: "
                + normalise(tag));

        // Hourly Post Counts
        System.out.println("\n--- Sliding Window ---");

        int[] hourlyPosts = {1, 8, 5, 5, 6};

        System.out.println("Hourly posts: "
                + Arrays.toString(hourlyPosts));

        System.out.println("Enter window size:");
        int k = sc.nextInt();

        try {
            System.out.println("Maximum posts in window: "
                    + maxWindow(hourlyPosts, k));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Prefix Sum
        System.out.println("\n--- Prefix Sum ---");

        int[] prefix = buildPrefix(hourlyPosts);

        System.out.println("Prefix Array: "
                + Arrays.toString(prefix));

        System.out.println("Posts from hour 1 to 4: "
                + rangeSum(prefix, 1, 4));

        // Two Pointers
        System.out.println("\n--- Two Pointer Technique ---");

        int[] sortedValues = {1, 2, 4, 7, 9};

        System.out.println("Sorted array: "
                + Arrays.toString(sortedValues));

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        int[] pair = pairWithSum(sortedValues, target);

        if (pair != null) {
            System.out.println("Pair found: "
                    + Arrays.toString(pair));
        } else {
            System.out.println("No pair found.");
        }

        // Reverse String
        System.out.println("\n--- String Reversal ---");

        sc.nextLine();

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.println("Reversed string: "
                + reverse(text));

        // Complexity Analysis
        System.out.println("\n--- Complexity Analysis ---");

        System.out.println("Normalization: O(n)");
        System.out.println("Sliding Window: O(n)");
        System.out.println("Prefix Sum Build: O(n)");
        System.out.println("Range Sum Query: O(1)");
        System.out.println("Two Pointers: O(n)");
        System.out.println("String Reversal: O(n)");

        System.out.println("\nModule 3 Completed!");

        sc.close();
    }
}