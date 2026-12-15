// Solution for the problem, Longest Consecutive Sequence in Arrays & Hashing.
class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> store = new HashSet<>();
        for (int num : nums) {
            store.add(num);
        }

        int result = 0;

        for (int num : store) {
            if (!store.contains(num - 1)) {
                int current = 1;
                while (store.contains(num + current)) {
                    current ++;
                }
                result = Math.max(result, current);
            }
        }

        return result;
    }
}
