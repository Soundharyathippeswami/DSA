
import java.util.Arrays;

public class TransformArray
{
    public static int[] changeNumbers(int arr[])
    {
        if(arr == null)
        {
            return new int[0];
        }

        int result[] = new int[arr.length];

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 != 0)
            {
                result[i] = arr[i] * 2;
            }
            else
            {
                result[i] = arr[i] / 2;
            }
        }

        return result;
    }

    public static void main(String[] args)
    {
        int arr[] = {4, 7, 10, 3};

        int result[] = changeNumbers(arr);

        System.out.println(Arrays.toString(result));
    }
}

