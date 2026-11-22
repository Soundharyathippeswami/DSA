
    
public class SignChanges
{
    public static int countChanges(int arr[])
    {
        if(arr == null || arr.length < 2)
            return 0;

        int count = 0;

        for(int i = 1; i < arr.length; i++)
        {
            if((arr[i - 1] > 0 && arr[i] < 0) ||
               (arr[i - 1] < 0 && arr[i] > 0))
            {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args)
    {
        int arr[] = {3, -2, -5, 4, 6, -1};

        System.out.println(countChanges(arr));
    }
}

    

