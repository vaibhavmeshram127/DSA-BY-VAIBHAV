class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st=new Stack<>();
        st.push(nums[nums.length-1]);
    
        for(int i=nums.length-2;i>=0;i--){
            while(!st.isEmpty() && nums[i]>=st.peek() ){
                st.pop();
            }
            st.push(nums[i]);

        }
        int[] ans=new int[nums.length];
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty() && nums[i]>=st.peek()){
                st.pop();
            }
            if(st.isEmpty()){
            ans[i]=-1;
            st.push(nums[i]);
            }else{
                ans[i]=st.peek();
                st.push(nums[i]);

            }

        }
        
        return ans;

        
    }
}