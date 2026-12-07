class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product=1;
        int count=0;
        for(int num:nums){
            if(num==0){
                count++;
            }else{
                product*=num;
            }
        }
        int[] result=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(count>1 || (count==1 && nums[i]!=0)){
                result[i]=0;
            }else if(count==1 && nums[i]==0){
                result[i]=product;
            }else{
                result[i]=product/nums[i];
            }
        }
        return result;
    }
}  
