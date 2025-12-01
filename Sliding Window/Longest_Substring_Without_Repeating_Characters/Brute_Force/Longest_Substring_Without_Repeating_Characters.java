public class Longest_Substring_Without_Repeating_Characters {

    // Brute Force Approach O(n^3)
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (allUnique(s, i, j)) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }
        return maxLen;
    }

    // Helper function to check if substring has all unique characters
    private boolean allUnique(String s, int start, int end) {
        boolean[] visited = new boolean[128]; // ASCII character tracking

        for (int i = start; i <= end; i++) {
            if (visited[s.charAt(i)]) {
                return false;  // repeated character found
            }
            visited[s.charAt(i)] = true;
        }
        return true;
    }

    public static void main(String[] args) {
       Longest_Substring_Without_Repeating_Characters obj =
            new Longest_Substring_Without_Repeating_Characters();  // create object to call non-static method
        String s = "abcabcbb";

        int ans = obj.lengthOfLongestSubstring(s); // calling function
        System.out.println(ans);  // Output: 3
    }
}
