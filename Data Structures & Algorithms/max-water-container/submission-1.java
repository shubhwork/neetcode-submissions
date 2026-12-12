class Solution {
    public int maxArea(int[] heights) {
      int maxVol=0;
      int left=0;
      int right=heights.length-1;
      while(left<right){
        int height=Math.min(heights[left],heights[right]);
        int currVol=height*(right-left);
        maxVol=Math.max(currVol,maxVol);
        if(heights[left]<heights[right])left++;
        else right--;
        } 
         return maxVol;
    }
}
