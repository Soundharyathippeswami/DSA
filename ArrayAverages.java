import java.util.Arrays;

public class ArrayAverages
{
    public static double[] getAverages(
        int a[], int b[], int c[])
    {
        double result[] = new double[3];

        result[0] = average(a);
        result[1] = average(b);
        result[2] = average(c);

        return result;
    }

    public static double average(int arr[])
    {
        if(arr == null || arr.length == 0)
            return 0.0;

        int sum = 0;

        for(int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];
        }

        return (double) sum / arr.length;
    }

    public static void main(String[] args)
    {
        int a[] = {10, 20, 30};
        int b[] = {5, 15};
        int c[] = {8, 8, 8, 8};

        double result[] = getAverages(a, b, c);

        System.out.println(Arrays.toString(result));
    }
}

    

