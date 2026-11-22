 class ShoppingSavings
{
    public static int getSavings(int a[], int b[])
    {
        if(a == null || b == null || a.length != b.length)
            return 0;

        int savings = 0;

        for(int i = 0; i < a.length; i++)
        {
            if(a[i] > b[i])
                savings = savings + (a[i] - b[i]);
            else
                savings = savings + (b[i] > a[i] ? a[i] - b[i] : 0);
        }

        return savings;
    }

    public static void main(String[] args)
    {
        int a[] = {90, 260, 70, 45};
        int b[] = {100, 250, 80, 40};

        System.out.println(getSavings(a, b));
    }
}

    

