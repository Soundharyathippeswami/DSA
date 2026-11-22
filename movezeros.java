import java.util.*;
public class movezeros 
{
    // public static int[] moveZerosToEnd(int arr[])
    // {
        // if(arr==null||arr.length==0)
        // {
        //     return new int[0];
        // }
        // int result[]=new int[arr.length];
        // int j=0;
        // for(int i=0;i<arr.length;i++)
        // {
        //     if(arr[i]!=0)
        //     {
        //         result[j]=arr[i];
        //         j++;
        //     }
        // }
         
        // Arrays.fill(result, j, result.length, 0);
        // return result;
        static void moveZeros(int[] arr) {
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
        if (arr[i] != 0) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j++;
        }
    }
}
    
        
    
    public static void main(String[]args)
    {
        int arr[]={0,5,0,3,8};
        //int arr[]=null;
        //int arr[]={};
        moveZeros( arr);
        
        System.out.println(Arrays.toString(arr));

    }
}
