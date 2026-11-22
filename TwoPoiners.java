public class TwoPoiners
{

    void PrintEndstoCenter(int nums[])
    {
        int leftindex=0;
        int rightindex=nums.length-1;
        while(leftindex<=rightindex)
        {
            if(nums[leftindex]==nums[rightindex])
            {
                System.out.print("-->"+nums[leftindex]);
            }
            else{

            

            System.out.print("-->"+nums[leftindex]+"-->"+nums[rightindex]);
            }

            leftindex++;
            rightindex--;
            
            


        }
        System.out.println();
        System.out.println();

    }

    void startFromCentertoends(int nums[])
    {
       int left;
       int right;

       //even lengthArray
       if(nums.length%2==0)
       {
            left=(nums.length-1)/2;//3rd index
            right=nums.length/2;//4rth index
       }
       else
       {
        left=nums.length/2;
        right=left;

       }

       while(left>=0 && right<=nums.length-1)
       {
        if(left==right)
        {
            
            System.out.print("-->"+nums[left]);

        }
        else
        {
            


        
        System.out.print("-->"+nums[left]+"-->"+nums[right]);
        }
        left--;
        right++;
       }
       System.out.println();
       System.out.println();
    }
    public static void main(String[]args)
    {
        int nums[]={1,2,3,4,5,6,7,8,9};
        int nums1[]={1,2,3,4,5,6,7,8};
        TwoPoiners obj=new TwoPoiners();
        obj.PrintEndstoCenter(nums);

         obj.PrintEndstoCenter(nums1);
         obj.startFromCentertoends(nums);
         obj.startFromCentertoends(nums1);





    }
    
}
