class Solution {
    public int largestAltitude(int[] gain) {
        int[] pSum=new int[gain.length+1];
        int sum=0;
        for(int i=0;i<=gain.length;i++){
            if(i==gain.length){
                
                pSum[i]=sum;
                continue;
            }
            pSum[i]=sum;
            sum=sum+gain[i];
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<pSum.length;i++){
            if(pSum[i]>max){
                max=pSum[i];
            }
        }
        return max;
        
    }
}