
import java.util.Arrays;

public class SumOfDigits
{
    public static int[] digitSum(int arr[])
    {
        if(arr == null)
            return new int[0];

        int result[] = new int[arr.length];

        for(int i = 0; i < arr.length; i++)
        {
            int num = Math.abs(arr[i]);
            int sum = 0;

            while(num > 0)
            {
                int digit = num % 10;
                sum = sum + digit;
                num = num / 10;
            }

            result[i] = sum;
        }

        return result;
    }

    public static void main(String[] args)
    {
        int arr[] = {123, 45, 9};

        System.out.println(Arrays.toString(digitSum(arr)));
    }
}

    

