class Solution {
    public int maxWidthOfVerticalArea(int[][] points) {
        int ans[]=new int[points.length];
        for(int i=0;i<points.length;i++){
                ans[i]=points[i][0];
        }
        Arrays.sort(ans);
        int max=0;
        for(int i=1;i<ans.length;i++){
            int diff=ans[i]-ans[i-1];
            if(max<diff){
                max=diff;
            }
        }
        return max;
    }
}