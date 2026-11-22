public class Evenandoddcount
{
    int[] getevenOdd(int arr[])
    {
        if(arr==null||arr.length==0)
        {
            return new int[]{0, 0};
            
        }
        int evencount=0;
        int oddcount=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<0)
            {
                arr[i]=-arr[i];
            }
            if(arr[i]%2==0)
            {
                evencount++;
            }
            else 
            {
                oddcount++;
            }
        }
        return new int[]{oddcount,evencount};
      


        }
        public static void main(String[]args)
        {
            //int arr[]={3, 8, 5, 12, 7};
            //int arr[]={-4,-5,-6,-7};
            //int arr[]={};
            //int arr[]=null;
            int arr[]={4,5,6,-1,-5};
           

            Evenandoddcount obj=new Evenandoddcount();
            int[] count=obj.getevenOdd( arr);
            System.out.println("["+count[0]+","+count[1]+"]");



        }
    }
