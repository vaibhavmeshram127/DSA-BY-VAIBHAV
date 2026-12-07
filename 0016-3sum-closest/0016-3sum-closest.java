class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closet=Integer.MAX_VALUE;
        int diff=Integer.MAX_VALUE;

        for(int i=0;i<nums.length;i++){
            int k=nums.length-1;
            int j=i+1;

            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum==target){
                    return sum;
                }
                if(sum>target){
                    int abb=sum-target;;
                    if(abb<diff){
                        diff=abb;
                        closet=sum;
                    }
                    k--;
                }
                if(sum<target){
                    int abb=Math.abs(sum-target);
                    if(abb<diff){
                        diff=abb;
                        closet=sum;
                    }
                    j++;


                }
               
                
            }

        }
        return closet;

        
    }
}