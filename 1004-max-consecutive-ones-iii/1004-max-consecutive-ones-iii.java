class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                if(k>0){
                    k--;
                    
                }  
                else{
                    max=Math.max(max,i-l);
                    while(nums[l]==1){
                        l++;

                    }
                    l=l+1;
                }
            }
            if(nums[i]==1){
                max=Math.max(max,(i-l)+1);
                
            }
            if(i==nums.length-1){
                max=Math.max(max,(i-l)+1);

            }

        }
        return max;
        

    }
}