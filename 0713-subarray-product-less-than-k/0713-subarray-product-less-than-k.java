class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int count=0;
        int prod=1;
        
        int j=0;
        for(int i=0;i<nums.length;i++){
            prod=prod*nums[i];
            while(j<=i && prod>=k){
                prod=prod/nums[j];
                j++;
            }

            count=count+(i-j)+1;
        }
        return count;
        
    }
}