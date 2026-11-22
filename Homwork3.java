 import java.util.Arrays;
 class Homwork3 
{
    public static int[] getEvenhalvedodddoubled(int []nums)
    {
        if(nums==null||nums.length==0)
        {
            return new int [0];
        }
        int result[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2==0)
            {
                result[i]=nums[i]/2;
            }
            else
            {
                result[i]=nums[i]*2;

            }
            
            

        }
        return result;

    }

    public static void main(String[]args)
    {
        // int nums[]={4,7,10,3};
        // int []nums={8,5,12};
        //int nums[]={3, 0, -4, -7};
        //int nums[]={};
        int nums[]=null;
         int[] result=getEvenhalvedodddoubled(nums);
        System.out.println(Arrays.toString(result));

    }
   
}
