class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty()){
                if(ch=='}'){
                    if(st.peek()=='{'){
                        st.pop();
                        continue;
                    }

                }
                if(ch==')'){
                    if(st.peek()=='('){
                        st.pop();
                        continue;
                    }

                }
                if(ch==']'){
                    if(st.peek()=='['){
                        st.pop();
                        continue;
                    }

                }

                

            }
            st.push(ch);
        }
        return st.isEmpty();
        
    }
}