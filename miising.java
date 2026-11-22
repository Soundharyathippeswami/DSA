public class miising 
{
    public static int missingElement(int nums[])
    {
        if(nums==null||nums.length==0)
        {
            return 0;
        }
        int n=nums.length+1;
        int expectedSum=n*(n+1)/2;
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum=sum+nums[i];

        }
        int missing=expectedSum-sum;
        return missing;
    }
    public static void main(String[]args)
    {
        int nums[]={1,2,4,5};
        int result=missingElement(nums);
        System.out.println(result);

    }
    
}
