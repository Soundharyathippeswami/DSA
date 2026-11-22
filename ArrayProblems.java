import java.util.*;
public class ArrayProblems
{
     //write a function which finds the sum of numbers ending with 4 from an integer array
    static int getSumOfNumberEndingWithDigit(int nums[],int digit)
    {
        if(nums==null||nums.length==0)
        {
            return 0;
        }
        int result=0;


        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%10==digit)
            {
                 result=result+nums[i];
            }

        }
        return result;

    }
    static void getUniqueElements(int arr[])
    {
        if(arr==null||arr.length<=1)
        {
            return;

        }
       
        int writeindex=1;
        for(int readindex=1;readindex<arr.length;readindex++)
        {

            
             if(arr[readindex]==arr[readindex-1])
            {
                continue;
            }
            else
            {
                arr[writeindex]=arr[readindex];
                writeindex++;
            }
           

        }
        //this condition is when one unique elemnts
        // if(writeindex==0)
        // {
        //     arr[writeindex]=arr[0];
        //     writeindex++;

        // }
        
        while(writeindex<arr.length)
        {
            arr[writeindex]=0;
            writeindex++;
        }
        return;
    }
    
            
        
   




    public static void main(String[]args)
    {
        int nums[]={4,14,24,30,54};
        int digit=4;
        System.out.println(getSumOfNumberEndingWithDigit(nums,digit));
        //testcases
        //int arr[]={1,1,1,1,1};-->testcase1
        //int arr[]={};-->testcase 2
        //int arr[]={1,2,2,3,4,6,24,25,25,54};
        int arr[]={1,1,1,1};


        //int arr[]={1,2,3,3,4,4,5};
        getUniqueElements(arr);
        System.out.println(Arrays.toString(arr));
        
    
    }


}
    

