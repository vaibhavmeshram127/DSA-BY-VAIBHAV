class Solution {
    public int pivotIndex(int[] nums) {
        int[] leftSum=new int[nums.length];
        int lSum=0;
        for(int i=0;i<nums.length;i++){
            leftSum[i]=lSum;
            lSum+=nums[i];
        }

        int[] rigthSum=new int[nums.length];
        int rSum=0;
        for(int i=nums.length-1;i>=0;i--){
            rigthSum[i]=rSum;
            rSum+=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            if(leftSum[i]==rigthSum[i]){
                return i;
            }
        }
        return -1;
    }
}