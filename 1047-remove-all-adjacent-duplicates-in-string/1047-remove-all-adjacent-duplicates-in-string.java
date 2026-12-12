class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            if(!st.isEmpty()){
                
                if(st.peek()==ch){
                    st.pop();
                    continue;
                }

            }
            st.push(ch);
        }
        String str="";
        while(!st.isEmpty()){
            str=str+st.pop();

        }
        return str;
        
    }
}