public class sumofarray {
    static int sum(int nums[])
    {
        
        int sum=0;
        if(nums==null)
        {
            return 0;
        }
        if(nums.length==0)
        {
            return 0;
        }
        for(int i=0;i<nums.length;i++)
        {
            sum=sum+nums[i];
        }
        return sum;

    }
public static void main(String[]args)
{
    //int nums[]={1,2,3,4,5};
    //int nums[]={-1,-2,-3,-4};
    //int nums[]={};
    int nums[]=null;

    System.out.println(sum(nums));
}
    
    
}
