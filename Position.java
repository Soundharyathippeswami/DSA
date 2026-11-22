public class Position 
{
    public static int positionsofarray(int []arr)
    {
        if(arr==null||arr.length==0)
        {
            return Integer.MIN_VALUE;
        }
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            if(i%2==0)
            {
                sum=sum+arr[i];
            }
        }
        return sum;
    }
    public static void main(String[]args)
    {
        int arr[]={10,3,20,7,30,8,10};
        int result=positionsofarray(arr);
        System.out.println(result);
    }
    
}
