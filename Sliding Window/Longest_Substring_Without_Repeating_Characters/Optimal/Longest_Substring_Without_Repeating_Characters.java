import java.util.Arrays;

public class Longest_Substring_Without_Repeating_Characters {

    // Optimal Sliding Window Approach O(n)
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) return 0;

        // Use 256 for extended ASCII; initialize with -1 to indicate unseen
        int[] lastIndex = new int[256];
        Arrays.fill(lastIndex, -1);

        int left = 0;      // start of current window
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // If current character seen before, move left to lastIndex + 1 (if it's within the current window)
            left = Math.max(left, lastIndex[c] + 1);

            // update maxLen for current window [left, right]
            maxLen = Math.max(maxLen, right - left + 1);

            // update last seen index of current character
            lastIndex[c] = right;
        }
        return maxLen;
    }

    public static void main(String[] args) {
       Longest_Substring_Without_Repeating_Characters obj =
            new Longest_Substring_Without_Repeating_Characters();  // create object to call non-static method
        String s = "abcabcbb";

        int ans = obj.lengthOfLongestSubstring(s); // calling function
        System.out.println(ans);  // Output: 3
    }
}
