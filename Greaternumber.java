
import java.util.Arrays;

public class Greaternumber
{
    int[] middlenumber(int arr[])
    {
        if(arr == null || arr.length == 0)
        {
            return new int[0];
        }

        int result[] = new int[arr.length];
        int j = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > 50 && arr[i] < 100)
            {
                result[j] = arr[i];
                j++;
            }
        }

        return Arrays.copyOf(result, j);
    }

    public static void main(String[] args)
    {
        int arr[] = {45, 67, 100, 52, 99, 120, 50};

        Greaternumber obj = new Greaternumber();
        int[] result = obj.middlenumber(arr);

        System.out.println(Arrays.toString(result));
    }
}
