 class CountPalindrome
{
    public static int countPalindrome(int arr[])
    {
        if(arr == null)
            return 0;

        int count = 0;

        for(int i = 0; i < arr.length; i++)
        {
            int num = arr[i];
            int original = num;
            int reverse = 0;

            if(num < 0)
                continue;

            while(num > 0)
            {
                int digit = num % 10;
                reverse = reverse * 10 + digit;
                num = num / 10;
            }

            if(original == reverse)
            {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args)
    {
        int arr[] = {121, 45, 7, 1331, 80};

        System.out.println(countPalindrome(arr));
    }
}


