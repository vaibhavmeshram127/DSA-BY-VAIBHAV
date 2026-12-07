class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(i>0 && nums[i]==nums[i-1]){
                i++;
            }
            int k=nums.length-1;
            int j=i+1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum<0){
                    j++;
                }
                else if(sum>0){
                    k--;
                }else{
                    List<Integer> soln=new ArrayList<>(Arrays.asList(nums[i],nums[j],nums[k]));
                    if(!ans.contains(soln)){
                        ans.add(soln);

                    }
                    
                    j++;
                    k--;
                    if(j<k && nums[k]==nums[k+1]){
                        k--;
                    }
                    if(j<k && nums[j]==nums[j-1]){
                        j++;
                    }
            



                }


            }

        }
        return ans;
        
    }
}