class Solution {
    public int maxFreqSum(String s) {
        int vcount=0;
        int ccount=0;
        for(int i = 0;i < s.length();i++){
        char c = s.charAt(i);
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){             
         int count=0;
        for(int j = 0;j < s.length();j++){
                   if(s.charAt(i)==s.charAt(j)){
                      count++;
                   }
                }  
                if(count>vcount){
                    vcount=count;
                }         
            }
            else{
                int count=0;
                for(int j = 0;j < s.length();j++){
                   if(s.charAt(i)==s.charAt(j)){
                      count++;
                   }
                }  
                if(count>ccount){
                    ccount=count;
                }         
            }
        }
        return vcount+ccount;
    }
}