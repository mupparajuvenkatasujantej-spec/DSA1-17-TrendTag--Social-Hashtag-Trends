import java.util.*;

/**
 * TrendTag: Social Hashtag Trends
 * A runnable Java demonstration of the DSA concepts in the presentation.
 */
public class TrendTag {

    // Module 1: Complexity and algorithmic thinking
    static int linearSearch(String[] tags, String key) {
        for (int i = 0; i < tags.length; i++) {
            if (tags[i].equals(key)) return i;
        }
        return -1;
    }

    static String mostFrequentBrute(String[] tags) {
        String best = null;
        int bestCount = 0;
        for (int i = 0; i < tags.length; i++) {
            int count = 0;
            for (int j = 0; j < tags.length; j++) {
                if (tags[i].equals(tags[j])) count++;
            }
            if (count > bestCount) {
                bestCount = count;
                best = tags[i];
            }
        }
        return best;
    }

    static Map<String, Integer> countTags(String[] tags) {
        Map<String, Integer> frequency = new LinkedHashMap<>();
        for (String tag : tags) {
            frequency.put(tag, frequency.getOrDefault(tag, 0) + 1);
        }
        return frequency;
    }

    static String mostFrequent(Map<String, Integer> frequency) {
        String best = null;
        int bestCount = 0;
        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() > bestCount) {
                bestCount = entry.getValue();
                best = entry.getKey();
            }
        }
        return best;
    }

    // Module 2: Recursion and recursive thinking
    static int total(int[] values, int index) {
        if (index == values.length) return 0;
        return values[index] + total(values, index + 1);
    }

    static boolean isPalindrome(String value, int left, int right) {
        if (left >= right) return true;
        if (value.charAt(left) != value.charAt(right)) return false;
        return isPalindrome(value, left + 1, right - 1);
    }

    static void subsets(String[] tags, int index, List<String> picked,
                        List<List<String>> result) {
        if (index == tags.length) {
            result.add(new ArrayList<>(picked));
            return;
        }
        subsets(tags, index + 1, picked, result); // Exclude current tag
        picked.add(tags[index]);
        subsets(tags, index + 1, picked, result); // Include current tag
        picked.remove(picked.size() - 1);         // Backtrack
    }

    static long fib(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n];
        memo[n] = fib(n - 1, memo) + fib(n - 2, memo);
        return memo[n];
    }

    // Module 3: Arrays, strings and core patterns
    static String normalise(String tag) {
        String cleaned = tag.trim().toLowerCase(Locale.ROOT);
        if (cleaned.isEmpty()) return "";
        return cleaned.startsWith("#") ? cleaned : "#" + cleaned;
    }

    static int maxWindow(int[] values, int k) {
        if (k <= 0 || k > values.length) {
            throw new IllegalArgumentException("Window size must be between 1 and array length.");
        }
        int sum = 0;
        for (int i = 0; i < k; i++) sum += values[i];
        int best = sum;
        for (int i = k; i < values.length; i++) {
            sum += values[i] - values[i - k];
            best = Math.max(best, sum);
        }
        return best;
    }

    static int[] buildPrefix(int[] values) {
        int[] prefix = new int[values.length + 1];
        for (int i = 0; i < values.length; i++) {
            prefix[i + 1] = prefix[i] + values[i];
        }
        return prefix;
    }

    // Inclusive range: left through right
    static int rangeSum(int[] prefix, int left, int right) {
        if (left < 0 || right < left || right >= prefix.length - 1) {
            throw new IllegalArgumentException("Invalid range.");
        }
        return prefix[right + 1] - prefix[left];
    }

    // Input array must already be sorted
    static int[] pairWithSum(int[] values, int target) {
        int left = 0, right = values.length - 1;
        while (left < right) {
            int sum = values[left] + values[right];
            if (sum == target) return new int[]{values[left], values[right]};
            if (sum < target) left++;
            else right--;
        }
        return null;
    }

    static String[] readTags(Scanner scanner) {
        System.out.println("Enter hashtags separated by commas.");
        System.out.println("Press Enter to use the PPT sample: #AI, #Java, #AI, #Python, #Java, #AI, #Technology");
        System.out.print("Your hashtags: ");
        String line = scanner.nextLine().trim();

        if (line.isEmpty()) {
            line = "#AI, #Java, #AI, #Python, #Java, #AI, #Technology";
        }

        List<String> cleaned = new ArrayList<>();
        for (String item : line.split(",")) {
            String tag = normalise(item);
            if (!tag.isEmpty()) cleaned.add(tag);
        }
        return cleaned.toArray(new String[0]);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("       TrendTag - Social Hashtag Trends");
        System.out.println("========================================\n");

        String[] tags = readTags(scanner);
        if (tags.length == 0) {
            System.out.println("No valid hashtags were entered.");
            scanner.close();
            return;
        }

        System.out.println("\n--- Hashtag Analysis ---");
        Map<String, Integer> frequency = countTags(tags);
        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println("Top tag (hash map)     : " + mostFrequent(frequency));
        System.out.println("Top tag (brute force)  : " + mostFrequentBrute(tags));
        System.out.println("Total hashtags         : " + tags.length);
        System.out.println("Linear search for #ai  : index " + linearSearch(tags, "#ai"));

        System.out.println("\n--- Recursion Demonstrations ---");
        int[] counts = new int[frequency.size()];
        int position = 0;
        for (int count : frequency.values()) counts[position++] = count;
        System.out.println("Recursive sum of tag counts: " + total(counts, 0));
        System.out.println("Is 'level' a palindrome?    : " + isPalindrome("level", 0, 4));

        String[] firstThree = Arrays.copyOf(tags, Math.min(3, tags.length));
        List<List<String>> groups = new ArrayList<>();
        subsets(firstThree, 0, new ArrayList<>(), groups);
        System.out.println("Hashtag groups (" + firstThree.length + " tags): " + groups.size());
        System.out.println("Groups: " + groups);

        long[] memo = new long[41];
        System.out.println("fib(40)                     : " + fib(40, memo));

        System.out.println("\n--- Hourly Trend Analysis ---");
        // Example hourly counts used to demonstrate the PPT algorithms.
        int[] hourlyPosts = {1, 8, 5, 5, 6};
        int[] prefix = buildPrefix(hourlyPosts);
        System.out.println("Hourly post counts          : " + Arrays.toString(hourlyPosts));
        System.out.println("Busiest 3-hour window       : " + maxWindow(hourlyPosts, 3));
        System.out.println("Posts in hours 1 to 4       : " + rangeSum(prefix, 1, 4));

        int[] sortedValues = {1, 2, 4, 7, 9};
        int[] pair = pairWithSum(sortedValues, 11);
        System.out.println("Pair with sum 11            : " + (pair == null ? "No pair" : Arrays.toString(pair)));

        System.out.println("\n--- Algorithm Complexity ---");
        System.out.println("Brute-force hashtag count : O(n^2) time");
        System.out.println("HashMap hashtag count     : O(n) average time, O(k) space");
        System.out.println("Sliding window            : O(n) time");
        System.out.println("Prefix sum                : O(n) build, O(1) per query");
        System.out.println("Two pointers              : O(n) time on sorted data");

        System.out.println("\nTrendTag analysis completed successfully!");
        scanner.close();
    }
}
