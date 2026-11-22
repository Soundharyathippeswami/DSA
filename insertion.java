
 class insertion 
{
    public static void insertionSort(int arr[])
    {
        for(int i=1;i<arr.length;i++)
        {
            int key=arr[i];
            for(int j=i-1;j>=0;j--)
            {
                if(arr[j]>key)
                {
                   arr[j+1]=arr[j];

                }
                else
                {
                    break;
                }
                arr[j]=key;
                
            
              
            }
        }
    }

     static void printElements(int arr[])
     {
        for(int i=0;i<arr.length;i++)
        {
        System.out.print( arr[i]+" ");

        }
     }
    public static void main(String[]args)
    {
        int arr[]={50,20,40,10,30};
        insertionSort(arr);
        printElements(arr);

    }

    
}
