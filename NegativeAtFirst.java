import java.util.Arrays;
public class NegativeAtFirst {
    public static int[] NegativeElementsAtTheFirst(int []nums)
    {
        if(nums==null||nums.length==0)
        {
            return new int[0];
        }
        int result[]=new int[nums.length];
        int j=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<0)

            {
                result[j]=nums[i];
                j++;
            }
        }


            
          for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= 0) {
                result[j] = nums[i];
                j++;
            }
        
        
             
         }
        
          return Arrays.copyOf(result,j);
          
    }

    public static void main(String[]args)
    {
        int nums[] = {4, -2, 7, -5, 0, -1, 3};
        int result[]=NegativeElementsAtTheFirst(nums);
        System.out.println(Arrays.toString(result));

    }
    
}
