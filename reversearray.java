import java.util.Arrays;

 class ReverseArray
{
    public static int[] reverse(int arr[])
    {
        if(arr == null)
        {
            return new int[0];
        }

        int result[] = new int[arr.length];
        int j = 0;

        for(int i = arr.length - 1; i >= 0; i--)
        {
            result[j] = arr[i];
            j++;
        }

        return result;
    }

    public static void main(String[] args)
    {
        int arr[] = {10, 20, 30, 40, 50};

        int result[] = reverse(arr);

        System.out.println(Arrays.toString(result));
    }
}

