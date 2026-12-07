class Solution {
    public int findUnsortedSubarray(int[] nums) {
       
        int max=Integer.MIN_VALUE;
        int p1=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=max){
                max=nums[i];
            }else{
                p1=i;

            }
        }
        int min=Integer.MAX_VALUE;
        int p2=0;
        for(int i=nums.length-1;i>=0;i--){
            if(nums[i]<=min){
                min=nums[i];
            }else{
                p2=i;

            }
        }
        if(p1==0 && p2==0 ){
            return 0;
        }
        return (p1-p2)+1;
        
    }
}