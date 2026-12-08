class Solution {
    public int singleNumber(int[] nums) {
        
        for(int i=0;i<nums.length;i++)
        {
            int count=0;
            for(int j=nums.length-1;j>=0;j--)
            {
            if(nums[i]==nums[j])
            {
                count++;

            }
            }
            if(count==1)
            {
                return nums[i];
            }
            

        
        }
        return 0;
        
    }
}