class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0;
        int right=0;
        int zero=0;
        int len=Integer.MIN_VALUE;
        while(right<nums.length){
            if(nums[right]==0){
                zero++;
            }
            if(zero>k){
                if(nums[left]==0){
                    zero--;
                }
                left++;

            }
            if(zero<=k){
                len=Math.max(len,(right-left)+1);
                
            }
            right++;

        }
        return len;
        
        
    }
}