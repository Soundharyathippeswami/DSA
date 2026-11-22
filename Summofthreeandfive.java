public class Summofthreeandfive 
{
public static int countNumbers(int arr[])
{
    if(arr == null)
        return 0;

    int count = 0;

    for(int i = 0; i < arr.length; i++)
    {
        if(arr[i] % 3 == 0 && arr[i] % 5 == 0)
        {
            count++;
        }
    }

    return count;
}
    public static void main(String[] args)
    {
        int arr[] = {15, 9, 30, 10, 45, 7};

        int result = countNumbers(arr);

        System.out.println(result);

    
}
}
