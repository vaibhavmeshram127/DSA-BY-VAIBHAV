class Solution {
    public int maxProduct(int[] nums) {
        int leftMax=Integer.MIN_VALUE;
        int prod=1;
        for(int i=0;i<nums.length;i++){
            prod=prod*nums[i];
            leftMax=Math.max(leftMax,prod);
            if(prod==0){
                prod=1;
            }

        }
        int rightMax=Integer.MIN_VALUE;
        int prod2=1;
        for(int i=nums.length-1;i>=0;i--){
            prod2=prod2*nums[i];
            rightMax=Math.max(rightMax,prod2);
            if(prod2==0){
                prod2=1;
            }

        }
        if(leftMax==Integer.MAX_VALUE && rightMax==Integer.MAX_VALUE){
            return 0;
        }
        if(leftMax>=rightMax){
            return leftMax;
        }else{
            return rightMax;
        }
        
    }
}