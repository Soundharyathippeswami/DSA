class FirstLastSum
{
    public static int getSum(int arr[])
    {
        if(arr == null || arr.length == 0)
        {
            return 0;
        }

        return arr[0] + arr[arr.length - 1];
    }

    public static void main(String[] args)
    {
        int arr[] = {7, 3, 9, 4};

        int result = getSum(arr);

        System.out.println(result);
    }
}

