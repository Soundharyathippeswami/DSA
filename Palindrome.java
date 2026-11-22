//import java.util.*;
class Evenodd{
    public int[] getEvenOddCount(int []nums)
    {
        if(nums==null||nums.length==0)
        {
            return new int[]{0,0};
        }
        // if(nums<0)
        // {
        //     nums=-nums;
        // }
        
        int oddcount=0;
        int evencount=0;
        
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<0)
            {
                nums[i]=-nums[i];
            }
            if(nums[i]%2==0)
            {
                evencount++;

            }
            else{

            
            oddcount++;
            }
        }
        return new int[]{oddcount,evencount};
    }
    public static void main(String[]args)
    {
        Evenodd obj=new Evenodd();
        int nums[]={3,8,5,12,7};
        int result[]=obj.getEvenOddCount(nums);
        System.out.println("["+result[0]+","+result[1]+"]");
       
        }


    }


