class Solution {
    public int maxArea(int[] nums) {
        int maxWater=Integer.MIN_VALUE;
        int i=0;
        int j=nums.length-1;
        while(i<j){
            if(nums[i] < nums[j]){
                int length=nums[i];
                int width=j-i;
                int area=length*width;
                maxWater=Math.max(maxWater,area);
                i++;
            }else{
                int length=nums[j];
                int width=j-i;
                int area=length*width;
                maxWater=Math.max(maxWater,area);
                j--;
            }
        }
        return maxWater;
        
    }
}