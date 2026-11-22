 class ClosestAverage
{
    public static int findClosest(int arr[])
    {
        if(arr == null || arr.length == 0)
        {
            return 0;
        }

        int sum = 0;

        // Step 1: Find sum
        for(int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];
        }

        // Step 2: Find average
        double avg = (double) sum / arr.length;

        // Step 3: Find closest number
        int closest = arr[0];
        double diff = Math.abs(arr[0] - avg);

        for(int i = 1; i < arr.length; i++)
        {
            double current = Math.abs(arr[i] - avg);

            if(current < diff)
            {
                diff = current;
                closest = arr[i];
            }
        }

        return closest;
    }

    public static void main(String[] args)
    {
        int arr[] = {5,5,2,9, 2, 5, 15};

        System.out.println(findClosest(arr));
    }
}

    

