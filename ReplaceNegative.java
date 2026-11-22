import java.util.Arrays;

public class ReplaceNegative
{
    public static int[] replaceNegative(int arr[])
    {
        if(arr == null)
        {
            return new int[0];
        }

        int result[] = new int[arr.length];

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < 0)
            {
                result[i] = 0;
            }
            else
            {
                result[i] = arr[i];
            }
        }

        return result;
    }

    public static void main(String[] args)
    {
        int arr[] = {5, -3, 8, -1, 0};

        int result[] = replaceNegative(arr);

        System.out.println(Arrays.toString(result));
    }
}

