import java.util.*;

public class TrendTagModule1 {

    // Linear Search - O(n)
    static int linearSearch(String[] tags, String key) {
        for (int i = 0; i < tags.length; i++) {
            if (tags[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }

    // Brute Force Frequency Count - O(n^2)
    static String mostFrequentBrute(String[] tags) {
        String best = null;
        int bestCount = 0;

        for (int i = 0; i < tags.length; i++) {
            int count = 0;

            for (int j = 0; j < tags.length; j++) {
                if (tags[i].equals(tags[j])) {
                    count++;
                }
            }

            if (count > bestCount) {
                bestCount = count;
                best = tags[i];
            }
        }

        return best;
    }

    // Optimized Frequency Count - O(n) average
    static Map<String, Integer> countTags(String[] tags) {
        Map<String, Integer> frequency = new LinkedHashMap<>();

        for (String tag : tags) {
            frequency.put(tag,
                frequency.getOrDefault(tag, 0) + 1);
        }

        return frequency;
    }

    // Find Most Frequent Hashtag
    static String mostFrequent(Map<String, Integer> frequency) {
        String best = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry :
                frequency.entrySet()) {

            if (entry.getValue() > max) {
                max = entry.getValue();
                best = entry.getKey();
            }
        }

        return best;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TRENDTAG MODULE 1 =====");
        System.out.println("Complexity and Algorithmic Thinking");

        System.out.println("Enter hashtags separated by commas:");
        String input = sc.nextLine();

        if (input.trim().isEmpty()) {
            input = "#AI,#Java,#AI,#Python,#Java,#AI,#Technology";
        }

        String[] tags = Arrays.stream(input.split(","))
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(s -> !s.isEmpty())
                .map(s -> s.startsWith("#") ? s : "#" + s)
                .toArray(String[]::new);

        if (tags.length == 0) {
            System.out.println("No valid hashtags entered.");
            sc.close();
            return;
        }

        System.out.println("\nHashtags: " + Arrays.toString(tags));

        // Brute Force
        System.out.println("\n--- Brute Force Approach ---");
        System.out.println("Most frequent hashtag: "
                + mostFrequentBrute(tags));

        // Optimized Approach
        System.out.println("\n--- Optimized HashMap Approach ---");

        Map<String, Integer> frequency = countTags(tags);

        for (Map.Entry<String, Integer> entry :
                frequency.entrySet()) {
            System.out.println(entry.getKey()
                    + " : " + entry.getValue());
        }

        System.out.println("Most frequent hashtag: "
                + mostFrequent(frequency));

        // Linear Search
        System.out.println("\n--- Linear Search ---");

        int index = linearSearch(tags, "#ai");

        System.out.println("Search for #ai: Index " + index);

        // Complexity Comparison
        System.out.println("\n--- Complexity Analysis ---");

        System.out.println("Linear Search: O(n)");
        System.out.println("Brute Force: O(n^2)");
        System.out.println("HashMap Counting: O(n) average");
        System.out.println("Finding Maximum: O(k)");

        System.out.println("\nSpace Complexity:");
        System.out.println("Brute Force: O(1) auxiliary space");
        System.out.println("HashMap: O(k) space");

        System.out.println("\nModule 1 Completed!");

        sc.close();
    }
}