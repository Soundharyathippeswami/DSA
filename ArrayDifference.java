
    
import java.util.Arrays;

public class ArrayDifference
{
    public static int[] getUnique(int a[], int b[])
    {
        if(a == null || b == null)
            return new int[0];

        int result[] = new int[a.length];
        int j = 0;

        for(int i = 0; i < a.length; i++)
        {
            boolean found = false;

            for(int k = 0; k < b.length; k++)
            {
                if(a[i] == b[k])
                {
                    found = true;
                    break;
                }
            }

            if(!found)
            {
                result[j] = a[i];
                j++;
            }
        }

        return Arrays.copyOf(result, j);
    }

    public static void main(String[] args)
    {
        int a[] = {1, 4, 6, 8, 10};
        int b[] = {4, 8, 12};

        System.out.println(Arrays.toString(getUnique(a, b)));
    }
}

    

