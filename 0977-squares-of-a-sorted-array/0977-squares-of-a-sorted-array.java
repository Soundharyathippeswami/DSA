class Solution {
    public int[] sortedSquares(int[] nums) {
        if(nums==null||nums.length==0)
        {
            return new int[]{};
        }
        int left=0;
        int right=left+1;
        int result[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            result[i]=nums[i]*nums[i];
            
        }
        Arrays.sort(result);

        return result;
      

        
    }
}