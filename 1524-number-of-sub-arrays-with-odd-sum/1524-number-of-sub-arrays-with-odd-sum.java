class Solution {
    public int numOfSubarrays(int[] arr) {
        int[] prefix=new int[arr.length];
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            prefix[i]=sum;   
        }
        int even=1;
        int odd=0;
        int count=0;
        for(int i=0;i<prefix.length;i++){
            if(prefix[i]%2==0){
                count=(count+odd) % 1000000007;
                even++;

            }else{
                count=(count+even) % 1000000007;
                odd++;

            }

        }
        // if(count>Integer.MAX_VALUE || count<Integer.MIN_VALUE){
        //     return 10^9+7%count;
        // }
        return count;
        
    }
}