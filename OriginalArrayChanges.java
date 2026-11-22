public class OriginalArrayChanges 
{
    //print array as it is
    static void printArray(int []arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]+" ");

        }
        System.out.println();
    }
    //method changes
    static void change(int[]x)

    {
        System.out.println("before modification");
        printArray(x);
        x[0]=999;

        System.out.println("After modification");
        System.out.println(x);

    }



    public static void main(String[]args)
    {
        int []a={10,20,30,40};
        System.out.println("Before calling");
        printArray(a);
        change(a);
        System.out.println("After calling");
        printArray(a);//999 20 30
    }
    
}
