class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int digit=nums[0];
        int count=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==digit){
                count++;
            }else{
                if(count>nums.length/2){
                    return digit;
                }else{
                    digit=nums[i];
                    count=1;
                }
            }

        }

        return digit;
        
    }
}