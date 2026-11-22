public class IncreasingOrder {
    

    public static boolean isIncreasing(int arr[])
    {
        if(arr == null)
        {
            return false;
        }

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] <= arr[i - 1])
            {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args)
    {
        int arr[] = {2, 5, 9, 14};

        boolean result = isIncreasing(arr);

        System.out.println(result);
    }
}

    

