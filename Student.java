public class Student 
{
    public static int count(int arr[])
    {
        if(arr==null || arr.length==0)
        {
            return Integer.MAX_VALUE;
        }
        int count=0;
        for(int i=0;i<arr.length ;i++)
        {
            if(arr[i]>=35)
            {
                count++;
            }


        }
        return count;
    }
    public static void main(String[]args)
    {
        int arr[]={40,25,35,90,18};
        int result=count(arr);
        System.out.println(result);
    }
    
}
