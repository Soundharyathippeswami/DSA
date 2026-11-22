public class ShoppingDiscount
{
    public static double finalAmount(int arr[])
    {
        if(arr == null)
        {
            return 0.0;
        }

        int total = 0;

        for(int i = 0; i < arr.length; i++)
        {
            total = total + arr[i];
        }

        if(total > 1000)
        {
            return total * 0.90;
        }

        return total;
    }

    public static void main(String[] args)
    {
        int arr[] = {400, 350, 450};

        double result = finalAmount(arr);

        System.out.println(result);
    }
}

