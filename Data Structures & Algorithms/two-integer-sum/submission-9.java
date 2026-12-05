class Solution {
    public int[] twoSum(int[] nums, int target) {
      for(int i=0;i<nums.length-1;i++){
        int tempSum=nums[i];
        for(int j=i+1;j<nums.length;j++){
            int currSum=tempSum+nums[j];
            if(currSum==target){
                return new int[]{i,j};
                }
                else{
                    currSum=tempSum;
                }
            }
        } 
        return new int[]{};  
    }
}
