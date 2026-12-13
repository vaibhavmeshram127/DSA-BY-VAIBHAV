class Solution {
    public int maxAscendingSum(int[] nums) {
        int max=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i-1]){
                max=max+nums[i];
            }
            else{
                break;
            }
            
        }
        int track=0;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>track){
                sum=sum+nums[i];
                track=nums[i];
            }else{
                if(sum>max){
                    max=sum;
                }
                sum=nums[i];
                track=nums[i];
                
            }
            if(sum<0){
                sum=0;
            }
            

        }
        return Math.max(max,sum);

        
    }
}