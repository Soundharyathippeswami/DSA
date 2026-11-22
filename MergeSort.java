public class MergeSort {

    public static void MergeFun(int nums[], int low, int high, int mid) {

        if (nums == null || nums.length == 0 )
        {
            return;
        }
        if( low < 0 || high >= nums.length || low >= high) 
        {
            return;
        }

        int[] temp = new int[high-low+1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) 
        {
            if (nums[i] <= nums[j]) 
            {
                temp[k] = nums[i];
                i++;
            } 
            else 
            {
                temp[k] = nums[j];
                j++;
            }
            k++;
        }

        while (i <= mid) 
        {
            temp[k] = nums[i];
            i++;
            k++;
        }

        while (j <= high) 
            {
            temp[k] = nums[j];
            j++;
            k++;
        }

        for (i = low, k = 0; i <= high; i++, k++) {
            nums[i] = temp[k];
        }
    }

    public static void mergeSort(int[] nums, int low, int high) {

        if (nums == null || nums.length <= 0 )
        {
            return;
        }
         if(low < 0 || high >= nums.length || low >= high) 
        {
            return;
        }
       

        int mid = low + ((high - low) / 2);
        mergeSort(nums, low, mid);
        mergeSort(nums, mid + 1, high);
        MergeFun(nums, low, high, mid);
    }

    public static void main(String[] args) {

        int nums[] = {10,4,8,5,6,3,7,2,1};
        int low=0;
        int high=nums.length-1;
        mergeSort(nums,low,high);
        for(int i=0;i<nums.length;i++)
        {
            System.out.print(nums[i]+" ");
        }


       

    

        
    }
}