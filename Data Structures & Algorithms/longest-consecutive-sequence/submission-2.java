class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hash = new HashSet<>();
        for (int num : nums) {
            hash.add(num);
        }
        int lgs = 0;
        for (int num : hash) {
            if (!hash.contains(num - 1)) {
                int count = 1;
                int current = num;
                while (hash.contains(current + 1)) {
                    current++;
                    count++;
                }
                lgs = Math.max(lgs, count);
            }
        }
        return lgs;
    }
}
