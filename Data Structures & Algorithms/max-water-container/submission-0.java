class Solution {
    public int maxArea(int[] heights) {
        int max=Integer.MIN_VALUE;
        int i=0,j=heights.length-1;
        while(i<j){
            int x=Math.min(heights[i],heights[j]);
            max=Math.max(max,x*(j-i));
            if(heights[i]<heights[j]) i++;
            else j--;
        }
        return max;
    }
}
