class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> container =new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int rem=target-nums[i];
            if(container.containsKey(rem)){
                return new int[] {container.get(rem),i};
            }else{
                container.put(nums[i],i);
            }
        }
        return new int[] {};
    }
}
