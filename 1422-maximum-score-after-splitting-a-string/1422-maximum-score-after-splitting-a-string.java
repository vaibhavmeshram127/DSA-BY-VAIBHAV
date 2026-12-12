class Solution {
    public int maxScore(String s) {
        char[] arr=s.toCharArray();
        int[] zero=new int[s.length()-1];
        int count=0;
        for(int i=0;i<s.length()-1;i++){
            char ch=s.charAt(i);
            if(ch=='0'){
                count++;
            }
            zero[i]=count;
        }
        int[] ones=new int[s.length()];
        int count1=0;
        for(int i=s.length()-1;i>0;i--){
            char ch=s.charAt(i);
            if(ch=='1'){
                count1++;
            }
            ones[i]=count1;
        }
        int max=0;
        for(int i=0;i<zero.length;i++){
            int sum=zero[i]+ones[i+1];
            if(sum>max){
                max=sum;
            }
        }
        return max;
        

        
    }
}