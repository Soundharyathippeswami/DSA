import java.util.Arrays;

 class StepCounts
{
    public static int[] getStepCounts(int arr[])
    {
        if(arr == null || arr.length == 0)
        {
            return new int[]{0, 0};
        }

        int days = 0;
        int best = arr[0];

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > 10000)
            {
                days++;
            }

            if(arr[i] > best)
            {
                best = arr[i];
            }
        }

        return new int[]{days, best};
    }

    public static void main(String[] args)
    {
        int arr[] = {8000, 12000, 10500, 9000, 15000};

        int result[] = getStepCounts(arr);

        System.out.println(Arrays.toString(result));
    }
}

    

