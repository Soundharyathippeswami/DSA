public class Arrayslevel1 {
    // methods 1-print all the methods-->learning traversing the array
    void printElements( int []arr)

    {
        // for(int i=0;i<arr.length;i++)
        // {
        //     System.out.println(arr[i]+" ");
        // }
        int i=0;
        while(i<arr.length)
        {
            System.out.println(arr[i]+" ");
            i++;

        }

    }
    //Methods 2-print 1st ,middle and last-->index based access
    void printFirstMidLast(int []arr)
    {
        System.out.println("First:"+arr[0]);
        System.out.println("Middle:"+arr[arr.length/2]);
        System.out.println("Last:"+arr[arr.length-1]);
    }

    //Method 3-->printr length of an array--no need of loop
    //address also

    void printLength(int []arr)
    {
        System.out.println("Length and adrress");
        System.out.println(arr.length);
        System.out.println(arr);

    }

    //method 4:-->modify 3rd element-->it will tell how to update the array
    void modifyArray(int []arr)//10 20 30 40
    {
        arr[2]=100;//10 20 100 40
        System.out.println("After modify print elements");
        // for(int i=0;i<arr.length;i++)
        // {
        //     System.out.println(arr[i]+" ");
        // }
        int i=0;
        while(i<arr.length)
        {
            System.out.println(arr[i]+" ");
            i++;
        }
    }
        //method 5-->demo of reference copy
    void referenceCopy(int[]arr)

    {
        int[] copy=arr;
        System.out.println("Before copying");
        // for(int i=0;i<arr.length;i++)
        // {
        //     System.out.println(arr[i]);

        // }
        int i=0;
        while(i<arr.length)
        {
            System.out.println(arr[i]);
            i++;
        }
        copy[0]=100;
        System.out.println("After");
        // for(int i=0;i<arr.length;i++)
        // {
        //     System.out.println(arr[i]);
        // }
        i=0;
        while(i<arr.length)
        {
            System.out.println(arr[i]);
            i++;
        }
    }
    //method 6--different type of arrays
    void differentTypesofArray(int []numbers, 
                               double[] salaries,
                               char[] grades,
                               boolean[] status,
                               String[] names )
        
    {
        System.out.println("Integer Array");
        for(int i=0;i<numbers.length;i++)
        {
            System.out.println(numbers[i]);


        }
        //print rest of them as above except numbers
        for(int i=0;i<salaries.length;i++)
        {
            System.out.println(salaries[i]);

        }
        for(int i=0;i<grades.length;i++)
        {
            System.out.println(grades[i]);
        }
        for(int i=0;i<status.length;i++)
        {
            System.out.println(status[i]);
        }
        for(int i=0;i<names.length;i++)
        {
            System.out.println(names[i]);
        }
        




    }
    //method seven -->empty array
    void EmptyArray(int []a)
    {
        System.out.println("Empty");
        System.out.println("length:"+a.length);
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
    }
    // ===method void nullArr -8===
    void nullArray(int b[])
    {
        System.out.println("Null array");
        System.out.println(b);


    }
    //method 9:orriginal 


    public static void main(String[]args)
    {
        Arrayslevel1 obj=new Arrayslevel1();
        int arr[]={10,20,30,40};
        //method 1
       obj.printElements(arr);

       //method 2
       obj.printFirstMidLast(arr);

       //method 3
       obj.printLength(arr);

       //method 4
       obj.modifyArray(arr);

       //method 5
       obj.referenceCopy(arr);

       //method 6
       int numbers[]={11,12,13};
       double salaries[]={25000,50000,30000.75};
       char grades[]={'A','B','C'};
       boolean status[]={true,false,true};
       String names[]={"Soundharya","Priya","Keerthi"};


       obj.differentTypesofArray(numbers, salaries, grades,status, names);
       //method 7
       int []a={};
       obj.EmptyArray(a);


       //method 8
       int b[]=null;
       obj.nullArray(b);


    }




    
}
