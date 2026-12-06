class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> container =new HashSet<>();
        for(int i:nums){
            if(container.contains(i)) return true;
            else container.add(i);
        }
        return false;
    }
}