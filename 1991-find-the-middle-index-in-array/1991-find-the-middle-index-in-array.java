class Solution {
    public int findMiddleIndex(int[] nums) {
        int[] pSum=new int[nums.length];
        int pri=0;
        for(int i=0;i<nums.length;i++){
            pSum[i]=pri;
            pri=pri+nums[i];
        }
        
        int[] poSum=new int[nums.length];
        int po=0;
        for(int i=nums.length-1;i>=0;i--){
            poSum[i]=po;
            po=po+nums[i];
        }
        for(int i =0;i<nums.length;i++){
            if(pSum[i]==poSum[i]){
                return i;
            }
        }
        return -1;
    }
}