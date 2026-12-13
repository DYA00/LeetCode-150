// Solution for the problem, Valid Palindrome in Two Pointers.
class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !isValid(s.charAt(left))) {
                left ++;
            }

            while (left < right && !isValid(s.charAt(right))) {
                right --;
            }

            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left ++;
            right --;
        }

        return true;
    }

    public boolean isValid(char c) {
        return (c >= 'a' && c <= 'z' ||
                c >= 'A' && c <= 'Z' ||
                c >= '0' && c <= '9');
    }
}
