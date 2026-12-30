class Solution {
    public List<Integer> findMissingElements(int[] nums) {
       List<Integer> ans=new ArrayList<>();
       Arrays.sort(nums);
       int start=nums[0];
       int end=nums[nums.length-1];
       int index=0;
       for(int i=start;i<=end;i++){
          if(nums[index]!=i){
             ans.add(i);
          }else{
            index++;
          }
       }
       return ans;
    }
}