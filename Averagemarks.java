public class Averagemarks 
{
    double getAverage(int[]arr)
    {
        if(arr==null||arr.length==0)
        {
            return 0.0;

        }
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum=sum+arr[i];
        }
        double Average=(double)sum/arr.length;
        return Average;
    }
    public static void main(String[]args)
    {
        int []arr={70,85,90,55};
        Averagemarks obj=new Averagemarks();

        double result=obj.getAverage(arr);
        System.out.println(result);
    }
    
}
