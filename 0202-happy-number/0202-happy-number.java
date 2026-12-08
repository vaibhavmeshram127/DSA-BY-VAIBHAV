class Solution {
    public boolean isHappy(int n) {
        int slow=n;
        int fast=n;
        do{
            slow=seprate(slow);
            fast=seprate(seprate(fast));
            if(slow==fast && slow!=1){
                return false;
            }
        }while(slow!=fast);
        return true;
        
        

          
    }
    public int seprate(int n){
        int sum=0;
        while(n>0){
            int x=n%10;
            sum=sum+x*x;
            n=n/10;

        }
        return sum;
    }

}