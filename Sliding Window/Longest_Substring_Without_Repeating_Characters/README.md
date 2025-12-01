# Longest Substring Without Repeating Characters

## Problem Statement

Given a string s, find the length of the longest substring without repeating characters.

Examples:

- Input: "abcabcbb" → Output: 3 (substring: "abc")
- Input: "bbbbb" → Output: 1 (substring: "b")
- Input: "pwwkew" → Output: 3 (substring: "wke")

---

## Intuition 1 — Brute Force (Straightforward)

Idea

- Generate all possible substrings and check if each substring has all unique characters.
- If unique, update the maximum length.

How it works (high level)

1. Use two nested loops to form every substring (i..j), for each substring check uniqueness.
2. Use a helper like `boolean[] visited` or a `HashSet<Character>` to check if characters repeat in the substring.

Complexity

- Time: O(n^3) for the exact implementation in `Brute_Force/Longest_Substring_Without_Repeating_Characters.java` as written in this workspace because for each pair (i, j) we run a linear scan to check uniqueness. Some variants can be O(n^2) by improving the uniqueness check using sets while building the substring.
- Space: O(1) or O(k) for helper (128/256 boolean array or a set limited by character range).

When to use

- Useful to understand the problem and validate edge cases.
- Not optimal for large inputs; use only as teaching / testing method.

---

## Intuition 2 — Optimal Sliding Window (O(n))

Idea (the core intuition)

- Maintain a sliding window using two pointers: `left` and `right`. Expand `right` pointer by one character at a time.
- Keep track of each character's most recent index in an array or map (`lastIndex`). If you encounter a character already inside the current window, move `left` to the position just after the previous index of that repeated character.
- Update the maximum length at each step.

How it works (step-by-step)

1. Initialize `lastIndex` array (size 256 or 128 for ASCII) to -1 to indicate unseen characters.
2. Iterate `right` over each character in the string.
3. When reading `c`, set `left = max(left, lastIndex[c] + 1)` so `left` never moves backward.
4. Update `maxLen = max(maxLen, right - left + 1)`.
5. Set `lastIndex[c] = right`.

Why it works

- The window [left, right] is always a substring with unique characters.
- If you find a repeated character within the window, shifting `left` ensures you restore uniqueness without re-checking the whole window.

Complexity

- Time: O(n) — each character is processed once.
- Space: O(1) — lastIndex is an array of fixed size (e.g., 256). Alternatively, for full Unicode support, use a `HashMap<Character, Integer>` resulting in O(min(n, U)) space where U is character set size.

Where to find code in this repo

- Brute force: `Brute_Force/Longest_Substring_Without_Repeating_Characters.java`
- Optimal: `Optimal/Longest_Substring_Without_Repeating_Characters.java`

Example traces

- s = "abcabcbb"
  - Walk window forward: first 3 chars "abc" are unique. We later find a 'a' at position 3, move `left` to 1 → window remains of size <= 3.
  - Final max = 3.

Edge cases & notes

- Empty string: return 0.
- All same character: returns 1.
- Mix of characters beyond ASCII: if you expect Unicode, use `HashMap<Character, Integer>`.

---

## Running & Testing

To compile and run the Optimal implementation (from the `Optimal` folder):

```bash
cd "Sliding Window/Longest_Substring_Without_Repeating_Characters/Optimal"
javac Longest_Substring_Without_Repeating_Characters.java
java Longest_Substring_Without_Repeating_Characters
```

You should see `3` for the built-in sample in `main`.

---

## References & Further Reading

- Sliding Window technique (common for substring/subarray problems)
- Leetcode 3: Longest Substring Without Repeating Characters

---

If you want, I can also add a `README.md` to other problems or add unit tests for multiple edge cases.
