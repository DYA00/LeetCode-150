// Solution for the problem, Container with Most Water in Two Pointers.
class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int maxArea = Integer.MIN_VALUE;

        while (left < right) {
            int width = right - left;
            int height = Math.min(heights[left], heights[right]);
            maxArea = Math.max(maxArea, width * height);
            if (heights[left] < heights[right]) {
                left ++;
            }
            else {
                right --;
            }
        }

        return maxArea;
    }
}
