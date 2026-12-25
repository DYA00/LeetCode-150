// Solution for the problem, Longest Repeating Characters Replacement in Sliding Window.
class Solution {
    public int characterReplacement(String s, int k) {
        HashSet<Character> charSet = new HashSet<>();
        int result = 0;

        for (char c : s.toCharArray()) {
            charSet.add(c);
        }

        for (char c : charSet) {
            int left = 0;
            int count = 0;

            for (int right = 0; right < s.length(); right++) {
                if (s.charAt(right) == c) {
                    count ++;
                }
                
                while ((right - left + 1) - count > k) {
                    if (s.charAt(left) == c) {
                        count --;
                    }

                    left ++;
                }

                result = Math.max(result, right - left + 1);
            }
        }

        return result;
    }
}
