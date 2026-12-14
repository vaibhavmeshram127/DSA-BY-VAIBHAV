class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum=0;
        int len=Integer.MAX_VALUE;
        int j=0;
        
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
            if(sum>=target){
                while(j<=i && sum>=target){
                    len=Math.min(i-j+1,len);
                    sum=sum-nums[j];
                    j++;
                }

            }
            // if(sum>=target){
            //     len=Math.min(i-j+1,len);
            // }
        }
        if(len==Integer.MAX_VALUE){
            return 0;
        }else{
            return len;
        }
    }
}