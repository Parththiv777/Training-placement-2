class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        Arrays.sort(nums);
        ArrayList<Integer> arr=new ArrayList<>();
        int num=0;
        int count=0;
        int index=0;
        for(int i=nums.length-1;i>=0;i--){
            if(count==k){
               break;
            }else{
                if(nums[i]!=num){
                   arr.add(nums[i]);
                   count++;
                   num=nums[i];
                }
            }
        }
       int ans[]=new int[arr.size()];
       for(int j:arr){
         ans[index]=j;
         index++;
       }
       return ans;
    }
}