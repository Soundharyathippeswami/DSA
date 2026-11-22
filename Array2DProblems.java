import java.util.*;

public class Array2DProblems 
{
    static void twodimensinal(int arr[][])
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



    //level 1
    static void arrayReference(int arr[][])
    {
        //to print arr address
        System.out.println(arr);
    }

    //print row adress
    static void rowadress(int arr[][])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println("Row "+i+" "+arr[i]);
        }
    }
    //print row count
    static void printRowcount(int arr[][])
    {
        System.out.println(arr.length);
    }

    //print column count

    static void printColumnCount(int arr[][])
    {
        System.out.println(arr[0].length);
    }


    //print 1st row
    static void printFirstRow(int arr[][])
    {
        for(int j=0;j<arr[0].length;j++)
        {
            System.out.print(arr[0][j]+" ");
        }
    }

    //print last row
    static void printLastRow(int arr[][])
    {
        for(int j=0;j<arr[0].length;j++)
        {
            System.out.print(arr[arr.length-1][j]+" ");
        }
    }

    //print last column

    static void printlastColumn(int arr[][])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][arr[i].length-1]+" ");
        }
    }

    //print first column
    static void FirstColumn(int arr[][])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][0]+" ");
        }
    }

    //print first diagnal
    static void firstdiagnal(int arr[][])
    {

        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][i]+" ");
        }
    }

        //print second diagnal
        static void secondraydiagnal(int arr[][])
        {
            for(int i=0;i<arr.length;i++)
            {
                
                    System.out.println(arr[i][arr[i].length-1-i]);
            }
        }


        //Level 2

        static int sum(int arr[][])
        {
            int sum=0;
            for(int i=0;i<arr.length;i++)
            {
                for(int j=0;j<arr[i].length;j++)
                {
                    sum=sum+arr[i][j];
                }
            }
            return sum;
        }

        //maximum element

        static int max(int arr[][])
        {
            int max=arr[0][0];
            for(int i=0;i<arr.length;i++)
            {
                for(int j=0;j<arr[0].length;j++)
                {
                    if(arr[i][j]>max)
                    {
                        max=arr[i][j];
                    }
                }
            }
            return max;
        }


        static int getmin(int arr[][])
        {
            int min=arr[0][0];//integer max_value
            for(int i=0;i<arr.length;i++)
            {
                for(int j=0;j<arr[i].length;j++)
                {
                    if(arr[i][j]>min)
                    {
                        min=arr[i][j];

                    }
                }
            }
            return min;
        }

        static int[] getEvencountOddcount(int arr[][])
        {
            int evencount=0;
            int oddcount=0;
            for(int i=0;i<arr.length;i++)
            {
                for(int j=0;j<arr[i].length;j++)
                {
                    if(arr[i][j]%2==0)
                    {
                        evencount++;
                    }
                    else{
                        oddcount++;
                    }
                }
            }
            return new int[]{evencount,oddcount};
        }


        //Search elemnt in a matrix

        static boolean isKeyPresent(int arr[][],int key)
       
        {
            
            for(int i=0;i<arr.length;i++)
            {
                for(int j=0;j<arr[i].length;j++)
                {
                    if(arr[i][j]==key)
                    {
                        System.out.println("Element found at row"+i);
                        return true;

                        
                    }
                }
                   
                        System.out.println("Element not found");
             }
                return false;
            

        }

        static int getMainDiagnalsum(int arr[][])
        {
            int sum=0;
            for(int i=0;i<arr.length;i++)
            {
                // for(int j=0;j<arr[i].length;j++)
                // {
                //     if(i==j)
                //     {
                        sum=sum+arr[i][i];
                    // /}
                }
            
            return sum;

        }

        static int getSecondaryDiagnalSum(int arr[][])
        {
            int sum=0;
            for(int i=0;i<arr.length;i++)
            {
                

                
                sum=sum+arr[i][arr[i].length-1-i];
                }
            
            return sum;
        }

        





    public static void main(String[]args)
    {
        int arr[][]={{3,5,9},{7,6,2},{4,8,1}};
        System.out.println("To print array matrix");
        twodimensinal(arr);
        System.out.println();

        System.out.println(" to print  adress of matrix");
        arrayReference(arr);
        System.out.println();

        System.out.println("to print row adress");
        rowadress(arr);
        System.out.println();

        System.out.println("to print array rowcount");
        printRowcount(arr);
        System.out.println();

        System.out.println("To print column count");
        printColumnCount(arr);
        System.out.println();

        System.out.println("To print first row");
        printFirstRow(arr);
        System.out.println();

        System.out.println("To print last row");
        printLastRow(arr);
        System.out.println();

        System.out.println("To print last column");
        printlastColumn(arr);
        System.out.println();

        System.out.println("To print first column");
        FirstColumn(arr);
        System.out.println();
        System.out.println("to print first diagnal");
        firstdiagnal(arr);
        System.out.println();

        System.out.println("to print last diagnal");
        secondraydiagnal( arr);
        System.out.println();

        System.out.println("Sum of Each digits");
        int result=sum(arr);
        System.out.println();
        System.out.println("Sum:"+result);


        System.out.println("maximum element");
        int res=max(arr);
        System.out.println("max:"+res);
        System.out.println();

        System.out.println("minimum elemnt");
        int ress=getmin(arr);
        System.out.println("Min:"+ress);
        System.out.println();

        System.out.println("Even and odd count");
        int res1[]=getEvencountOddcount(arr);
        System.out.println("["+res1[0]+","+res1[1]+"]");
        System.out.println(Arrays.toString(res1));


        
          boolean res2=isKeyPresent(arr, 9);
          System.out.println(res2);
          System.out.println();


        System.out.println("Get main diagnal sum");
        int result3=getMainDiagnalsum(arr);
        System.out.println("Main diganal sum:"+result3);
        System.out.println();

        System.out.println("Secondary diagnal sum");
        int result5=getSecondaryDiagnalSum(arr);
        System.out.println("secondary diagnal Sum:"+result5);


        

    }
    
}
