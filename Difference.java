public class Difference 
{
//     public static int Differenceoflands(int arr[])
//     {
//         if(arr==null &&arr.length==0)
//         {
//             return 0;
            
//         }
       

        
//         int largest=arr[0];
//         int smallest=arr[0];
        
//         for(int i=1;i<arr.length;i++)
//         {
//             if(arr[i]>largest)
//             {
                
//                 largest=arr[i];
//             }
//             else if(arr[i]<smallest)
//             {
//                 smallest=arr[i];
//             }
            
//         }
//         int difference=largest-smallest;
           
//          return difference;
//     }

//             public static void main(String[]args)
//             {
//                 int arr[]={14, 3, 27, 9};
//                 int result= Differenceoflands(arr);
//                 System.out.println(result);



//             }

        


    
// }
int getlargestSmallestdiff(int nums[])
{
    if(nums==null||nums.length==0)
    {
        return Integer.MIN_VALUE;
    }
    if(nums.length==1)
    {
        return 0;
       
    }


    int largest=nums[0];
    int smallest=nums[0];
    for(int i=1;i<nums.length;i++)
    {
        if(nums[i]>largest)
        {
            largest=nums[i];
        }
        else if(nums[i]<smallest)
        {
            smallest=nums[i];
        }



    }
    int difference=largest-smallest;
    return difference;

}
    public static void main(String[]args)
    {
        //int nums[]={14,3,27,9};
        //int nums[]={};
        //int nums[]=null;
        // int nums[]={-1,-2,-3,-4};
        //int nums[]={1};
        //int nums[]={1,2,3,4};
        //int nums[]={4,3,2,1};
        //int nums[]={-1,-2,3,4};
        int nums[]={5,9,4,5};

        Difference obj=new Difference();
        int result=obj.getlargestSmallestdiff(nums);
        System.out.println(result);
      

    }
}


