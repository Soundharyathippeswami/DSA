import java.util.Arrays;

public class reverse1usingtwopointer 
{

    static void reversetwopointers(int nums[])
    {
        int left=0;
        int right=nums.length-1;
        while(nums[left]<nums[right])
        {
            // if(nums[left]==nums[right])
            // {
            //     // System.out.println(nums[left]);
            //     return nums[left];
            // }
            
                int rev=nums[left];
                nums[left]=nums[right];
                nums[right]=rev;

                left++;
                right--;
            }
            System.out.println();

            
        }
     static void printfirstandlastelements(int nums[])
    {
        int left=0;
        int right=nums.length-1;
        
           int first= nums[left];
           int last=nums[right];
           System.out.println("First:"+first);
           System.out.println("Last:"+last);
//            static void printFirstAndLastElements(int[] nums) {
//     int left = 0;
//     int right = nums.length - 1;

//     // No printing here
// }

// public static void main(String[] args) {
//     int[] nums = {10, 20, 30, 40, 50};

//     printFirstAndLastElements(nums);

//     System.out.println(nums[0]);
//     System.out.println(nums[nums.length - 1]);
// }
// static int[] getFirstAndLastElements(int[] nums) {
//     int left = 0;
//     int right = nums.length - 1;

//     int first = nums[left];
//     int last = nums[right];

//     return new int[]{first, last};
//}



            

        }
        static void printSecondAndSecondLastElements(int[] nums) {
    for (int i = 0; i < nums.length; i++) {
        if (i == 1) {
            System.out.println(nums[i]);
        }

        if (i == nums.length - 2) {
            System.out.println(nums[i]);
        }
    }
}

    static void swapFirstAndSecondHalf(int[] nums) {
        int mid = nums.length / 2;

        int left = 0;
        int right = mid;

        while (left < mid) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right++;
        }
    }

    

    
       
       
        
    
    public static void main(String[]args)
    
    {
        int nums[]={10,20,30,40,50};
        reversetwopointers(nums);
        System.out.print(Arrays.toString(nums));
        System.out.println();
        printfirstandlastelements(nums);
        printSecondAndSecondLastElements(nums);
         int[] numss = {10, 20, 30, 40, 50, 60};

        swapFirstAndSecondHalf(numss);

        System.out.println(Arrays.toString(numss));
        
     


    }

    
}
