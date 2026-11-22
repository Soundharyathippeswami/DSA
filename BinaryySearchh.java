import java.util.Scanner;


public class BinaryySearchh 
{
    public static int binarySearch(int nums[],int key)
    {
        if(nums==null )
        {
            System.out.println("Array reference is null");
            return -1;
        }
        if(nums.length==0)
        {
            System.out.println("array is empty");
            return 0;

        }
        int low=0;
        int  high=nums.length-1;

        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(nums[mid]==key)
            {
                return mid;

            }
            else if(key<nums[mid])
            {
                high=mid-1;
            }
            else
            {
                low=mid+1;
            }

        }
        return -1;


    }
    
  
   





















    public static void main(String[]args)
    {
        int  nums[]={10,30,30,40,50};
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter element to Search: ");
        int key=sc.nextInt();
        int index=binarySearch(nums,key);
        if(index!=-1)
        {
            System.out.println("Elemnet is found at the index:"+" "+index);
        }
        else
        {
            System.out.println("Element is not found");

        }
        System.out.println();
        sc.close();
        
    
        


    }
    
    
}
