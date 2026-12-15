class Solution {
    public String removeDuplicates(String s, int k) {
        Stack<Character> st=new Stack<>();
        Stack<Integer> freqCount= new Stack<>();

        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            if(!st.isEmpty() && ch==st.peek()){
                int newCount=freqCount.peek()+1;
                if(newCount==k){
                    st.pop();
                    freqCount.pop();
                }else{
                    freqCount.pop();
                    freqCount.push(newCount);
                }
            }else{
                st.push(ch);
                freqCount.push(1);
            }

        }
        String ans="";
        while(!st.isEmpty()){
            char ch=st.pop();
            int count=freqCount.pop();
            for(int i=0;i<count;i++){

                ans=ans+ch;
            }
            
        }
        return ans;
    }
}