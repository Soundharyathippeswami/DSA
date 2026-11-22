
public class HotterDays
{
    public static int countHotterDays(int arr[])
    {
        if(arr == null || arr.length <= 1)
        {
            return 0;
        }

        int count = 0;

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > arr[i - 1])
            {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args)
    {
        int arr[] = {30, 32, 31, 35, 36, 34, 37};

        System.out.println(countHotterDays(arr));
    }
}

