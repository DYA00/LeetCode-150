// Solution for the problem, Longest Substring without Repeating Characters.
class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> chars = new HashSet<>();

        int left = 0;
        int result = 0;

        for (int right = 0; right < s.length(); right ++) {
            while (chars.contains(s.charAt(right))) {
                chars.remove(s.charAt(left));
                left ++;
            }
            chars.add(s.charAt(right));
            result = Math.max(result, right - left + 1);
        }

        return result;
    }
}
