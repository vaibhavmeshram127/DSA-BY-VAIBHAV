class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
            max=Math.max(sum,max);
            if(sum<0){
                sum=0;
            }
        }
        int tSum=0;
        for(int i=0;i<nums.length;i++){
            tSum=tSum+nums[i];
        }
        
        int min=Integer.MAX_VALUE;
        int Msum=0;
        for(int i=0;i<nums.length;i++){
            Msum=Math.min(nums[i],Msum+nums[i]);
            min=Math.min(min,Msum);
        }
        if(tSum==min){
            return max;
        }else{
            return Math.max(max,tSum-min);

        }
    
    }   
        
    
    
}