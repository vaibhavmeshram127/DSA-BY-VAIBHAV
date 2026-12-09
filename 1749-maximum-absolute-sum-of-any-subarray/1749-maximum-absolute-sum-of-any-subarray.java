class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
            max=Math.max(max,sum);
            if(sum<0){
                sum=0;
            }
        }

        int min=Integer.MAX_VALUE;
        int sum2=0;
        for(int i=0;i<nums.length;i++){
            sum2=Math.min(nums[i],sum2+nums[i]);
            min=Math.min(sum2,min);
        }
        // return sum2;

        return Math.max(max,Math.abs(min));


        
    }
}