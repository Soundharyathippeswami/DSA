import java.util.*;
public class leader {
    public static int[] leaderElement(int nums[])
    {
        if(nums==null||nums.length==0)
        {
            return new int[0];
        }
        int result[]=new int[nums.length];
        int count=0;
        for(int i=0;i<nums.length;i++)
        {boolean isleader=true;
            for(int j=i+1;j<nums.length;j++)
            {
            if(nums[i]<nums[j])
            {
                isleader=false;
                break;
            }}
            if(isleader)
            {
                result[count]=nums[i];
                count++;


                }
            
        }
        return Arrays.copyOf(result,count);
    }
    public static int[] leaderElement1(int nums[])
    {
        int result[]=new int[nums.length];
        int maxright=nums[nums.length-1];
        int count=0;
        for(int i=nums.length-1;i>=0;i--)
        {
            if(nums[i]>=maxright)
            {
               result[count]=nums[i];
               count++;
            }

        }
        return Arrays.copyOf(result,count);
        
    
    
    
    
    
    
    
    
    
    
    
    
    }

    public static void main(String[]args)
    {
        int nums[]={16,17,4,3,5,2};
        int result[]=leaderElement( nums);
        System.out.println(Arrays.toString(result));
        int result1[]=leaderElement( nums);
        System.out.println(Arrays.toString(result1));
    
    
    
}
}
