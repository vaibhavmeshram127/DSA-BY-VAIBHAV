class Solution {
    public int peakIndexInMountainArray(int[] nums) {

        int left=0;
        int right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(mid<nums.length-1 && nums[mid]<nums[mid+1]){
               
                left=mid;
                
            }
            else if(mid>0 && nums[mid-1]>nums[mid]){
               
                right=mid;
            
                
            }
            else{
                return mid;
            }
        }
        return -1;
        
    }
}