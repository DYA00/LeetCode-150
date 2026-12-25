// Solution for the problem, Permutation in String in Sliding Window.
class Solution {
    public boolean checkInclusion(String s1, String s2) {
         Map<Character, Integer> characters = new HashMap<>();
        for (char c : s1.toCharArray()) {
            characters.put(c, characters.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int count = 0;

        for (int right = 0; right < s2.length(); right++) {
            char rightChar = s2.charAt(right);

            if (characters.containsKey(rightChar)) {
                if (characters.get(rightChar) > 0) {
                    count++;
                }
                characters.put(rightChar, characters.get(rightChar) - 1);
            }

            if (right - left + 1 > s1.length()) {
                char leftChar = s2.charAt(left);
                if (characters.containsKey(leftChar)) {
                    if (characters.get(leftChar) >= 0) {
                        count--;
                    }
                    characters.put(leftChar, characters.get(leftChar) + 1);
                }
                left++;
            }

            if (count == s1.length()) {
                return true;
            }
        }

        return false;
    }
}
