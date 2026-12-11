class Solution {
    public boolean isHappy(int n) {
       
       
       
        for(int i=0;i<25;i++){
             int sum=0;
              int product=1;
            while(n>0){
                int digit=n%10;
                product=digit*digit;
                sum=sum+product;
                n=n/10;
            }
            n=sum;
            if(sum==1){
                return true;

            }
        }
        return false;
    }
}