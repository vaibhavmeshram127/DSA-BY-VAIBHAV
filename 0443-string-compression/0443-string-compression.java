class Solution {
    public int compress(char[] chars) {
        ArrayList<Character> ans=new ArrayList<>();
        if(chars.length==1){
            return 1;
        }
        ans.add(chars[0]);
        int count=1;
        
        for(int i=1;i<chars.length;i++){
            if(chars[i]==chars[i-1]){
                count++;
            }
            else{
                if(count>1){
                    String str=Integer.toString(count);
                    for(int j=0;j<str.length();j++){
                        ans.add(str.charAt(j));
                    }
                    
                    
                }
                
                ans.add(chars[i]);
                count=1;
                
            }
        }
        if(count>1){
            String str=Integer.toString(count);
            for(int j=0;j<str.length();j++){
                ans.add(str.charAt(j));
            }
            
            
        }
        for(int i=0;i<ans.size();i++){
            chars[i]=ans.get(i);
        }
        return ans.size();

        
    }
}