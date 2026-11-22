 class QuickSort
{
    public static int partition(int arr[], int low, int high)
    {
        int pivot = arr[low];
        int i = low;
        int j = high;

        while (i < j)
        {
            while (i <= high && arr[i] <= pivot)
            {
                i++;
            }
            

            while (j >= low && arr[j] > pivot)
            {
                j--;
            }

            if (i < j)
            {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;
    }

    public static void quickSort(int arr[], int low, int high)
    {
        if ( arr.length <= 1)
        {
        return ;
       
        }
        if(low >= high)
        {
            return;

        }
        if (low < high)
        {
            int Pivotindex = partition(arr, low, high);

            quickSort(arr, low, Pivotindex - 1);
            quickSort(arr, Pivotindex + 1, high);
        }
    }

    public static void main(String[] args)
    {
        int arr[] = {30,40,20,10,50,60,70,80};
        //int arr[]={1};
        
        //int arr[]={10,20,30,40,50,60};
        //int arr[]={1,1,1,1,1,1};
        
        quickSort(arr, 0, arr.length-1);

        for (int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
