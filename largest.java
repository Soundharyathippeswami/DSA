 class largest {
    static int getlargest(int nums[])
     {
       if(nums == null)
         {
          return 0;

        }
        if(nums.length==0)
        {
            return 0;
        }
         int largest=nums[0];
      
    
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]>largest)
            {
                largest=nums[i];

            }
        }
        return largest ;
      

       
     }
     public static void main(String[]args)
     {
        // int nums[]={1,2,3,4,5};
        // int nums[]={-1,-2,3,4,5};
        //int nums[]={0,0,0,0};
         int nums[]={};
        //int nums[]=null


        //int nums[]={-1,-2,-3,-4,-5};
        
        System.out.println("largest element is:");

        System.out.println(getlargest(nums));

      
     }
     
    }