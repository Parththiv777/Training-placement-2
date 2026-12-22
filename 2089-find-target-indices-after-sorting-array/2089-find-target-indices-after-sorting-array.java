class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        sorting(nums);
        List<Integer> ans=new ArrayList<>();
    //     int start=0;
    //     int end=nums.length-1;
    //     while(start<=end){
    //         int mid=start+(end-start)/2;
            
    //         if(nums[mid]>=target){
    //             end=mid-1;
    //         }
    //         else{
    //             start=mid+1;
    //         }
    //     }
    //     while(start<nums.length&&nums[start]==target){
    //         ans.add(start);
    //         start++;
    //     }
    //     return ans;
    for(int i=0;i<nums.length;i++){
        if(nums[i]==target){
            ans.add(i);
        }
    }
    return ans;
        
     }
    

    public void sorting(int[] nums){
        for(int i=0;i<nums.length;i++){
            for(int j=1;j<nums.length-i;j++){
                if(nums[j-1]>nums[j]){
                    int temp=nums[j-1];
                    nums[j-1]=nums[j];
                    nums[j]=temp;
                }
            }
        }
    }
}