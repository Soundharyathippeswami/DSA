public class Array2DLevel3Problems 
{

    public static void ReverseArray(int arr[][])
    {
        for(int i=0;i<arr.length;i++)
        {
            int left=0;
            int right=arr[i].length-1;
            while(left<right)
            {
                int temp=arr[i][left];
                arr[i][left]=arr[i][right];
                arr[i][right]=temp;
                left++;
                right--;

            }
        }

    }



        public static void Printarray(int arr[][])
        {
            for(int i=0;i<arr.length;i++)
            {
                for(int j=0;j<arr[i].length;j++)
                {
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
            

        }
        
    public static void printCornerElements(int arr[][])
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if((i==0 &&j==0)||(i==0 &&j==arr.length-1)||(i==arr.length-1 && j==0)||(i==arr.length-1 &&j==arr.length-1))
                {
                    System.out.print(arr[i][j]+" ");

                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

    }
    public static void PrintBoundaryelemnts(int arr[][])
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(i==0 ||j==0 ||j==arr.length-1||i==arr.length-1 )
                {
                    System.out.print(arr[i][j]+" ");

                }
                else
                {
                    System.out.print("  ");
                    
                }
            }
            System.out.println();
        }
    }

    static void PrintTransposeArray(int arr[][])
    {
        int temp[][]=new int[arr[0].length][arr.length];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                temp[i][j]=arr[j][i];
                
            }
            

        }

        //print transpoe
        for(int i=0;i<temp.length;i++)
        {
            for(int j=0;j<temp[i].length;j++)
            {
                System.out.print(temp[i][j]+" ");

            }
            System.out.println();

        }
        
    }

    //array multiplication

    public static void PrintMultiplicationMatrix(int nums1[][],int num2[][])
    {
        int result[][]=new int [nums1.length][num2[0].length];
        for(int i=0;i<nums1.length;i++)
        {
            for(int j=0;j<num2[0].length;j++)
            {
                for(int k=0;k<nums1[0].length;k++)
                {
                    result[i][j]=result[i][j]+nums1[i][k]*num2[k][j];
                    
                }
            }
        }
        for(int i=0;i<result.length;i++)
        {
            for(int j=0;j<result[0].length;j++)
            {
                System.out.print(result[i][j]+" ");

            }
            System.out.println();
        }
    }
    
    
  

    

    public static void main(String[]args)
    {
        int arr[][]={{3,5,9},{7,6,2},{4,8,1}};
        
        ReverseArray(arr);
        System.out.println();
        Printarray(arr);
        System.out.println();
        PrintBoundaryelemnts(arr);
        System.out.println();
        printCornerElements(arr);
        System.out.println();
        PrintTransposeArray(arr);
        System.out.println();
        int nums1[][]={{3,5,9},{7,6,2},{4,8,1}};
        int num2[][]={{1,0,0},{0,1,0},{0,0,1}};
    PrintMultiplicationMatrix(nums1,num2);
        
    }
    
}
