public class BestOver
{
    public static int mostRuns(int arr[])
    {
        if(arr == null || arr.length == 0)
            return 0;

        int max = arr[0];
        int over = 1;

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
                over = i + 1;
            }
        }

        return over;
    }

    public static void main(String[] args)
    {
        int arr[] = {6, 12, 4, 15, 9};

        System.out.println(mostRuns(arr));
    }
}

    

