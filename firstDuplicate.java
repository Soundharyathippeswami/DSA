public class firstDuplicate {
    static int getFirstduplicate(int arr[])
    {
        if(arr==null||arr.length==0)
        {
            return Integer.MIN_VALUE;
        }
        int count=0;
        int number=0;
        for(int i=0;i<arr.length;i++)
        {
            count=0;
           
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    count=count+1;
                }
            }
                if(count==1)
                {
                number=arr[i];
                   break;
                }
            }
                return number;
                
            }
            // other wauy
            public static int getfirstduplicate(int []nums)
            {
                if(nums==null||nums.length==0)
                {
                    return Integer.MIN_VALUE;
                }
                int duplicateNumber=0;
                for(int i=0;i<nums.length-1;i++)
                {
                    if(nums[i]==nums[i+1])
                    {
                        duplicateNumber=nums[i];
                        break;
                    }
                }
                return duplicateNumber;
            }
            

        
        
        

        

    
    public static void main(String[] args) {
        int arr[]={1,2,3,3,4,5};
        int nums[]={1,2,3,0,6,5,3,3};
        System.out.println(getfirstduplicate(nums));
        System.out.println(getFirstduplicate(arr));


    }    
    
}
