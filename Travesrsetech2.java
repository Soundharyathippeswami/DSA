public class Travesrsetech2 
{

    void printReverseArray(int nums[])
    {
        for(int i=nums.length-1;i>=0;i--)//Right to left
        {
            System.out.print(nums[i]+" ");
        }
        System.out.println();

    }

    //task -2;
    void PrintIndexAndValue(int nums[])//left to right
    {
        System.out.println("\n\n Print values and index");
        for(int i=0;i<nums.length;i++)
        // for(int i=0;i<=(nums.length-1)/2;i++)
        {
            System.out.println("Index:"+" "+i+" "+"Value:"+" "+nums[i]);
        }

    }
    //task 3
    void PrintFirsthalf(int nums[])
    {
        System.out.println("\n\n Print the half values");
        for(int i=0;i<nums.length/2;i++)
        {
            System.out.println(nums[i]+" ");
        }
        System.out.println();
    }


    //task 4--second half-->home work
    void printSrcondhalf(int nums[])
    {
        System.out.println("Printing second half elemnts");
        for(int i=nums.length/2;i<nums.length;i++)
        {
            System.out.println(nums[i]+" ");
        }
        System.out.println();
    }

    //task-5 alternate elemnts

    void printAlternateFromstart(int nums[])
    {
        System.out.println("alternate from start");
        for(int i=1;i<nums.length;i+=2)
        {
            System.out.println(nums[i]);
        }
        System.out.println();
    }

    //task 6
    void printAlternateFromEnd(int nums[])
    {
        System.out.println("Alternate from end");

        for(int i=nums.length-1;i>=1;i-=2)
        {
            System.out.println(nums[i]);
        }
        System.out.println();
    }
    //task even index
    void printevenindexvalues(int nums[])
    {
        System.out.println("Print even index values");

        for(int i=0;i<nums.length;i++)
        {
            if(i%2==0)
            {
                System.out.println(nums[i]);
            }
        }
        System.out.println();
    }


    void printoddindexvalues(int nums[])
    {
        System.out.println("Print odd index values");

        for(int i=0;i<nums.length;i++)
        {
            if(i%2!=0)
            {
                System.out.println(nums[i]);
            }
        }
        System.out.println();
    }


    void printGreaterThanGiven(int nums[],int number)
    {
        System.out.println("Print greater than number");

        number=10;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>number)
            {
                System.out.println(nums[i]);
            }

        }
        System.out.println();
    }

    //between given elements
    void printBetweengivenelements(int nums[],int num1,int num2)
    {
        System.out.println("\n\n Print between elements");
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>10 &&nums[i]<40)
            {
                System.out.println(nums[i]);
            }

        }
    }









    public static void main(String[]args)
    {
        int nums[]={10,20,30,40};

        Travesrsetech2 obj=new Travesrsetech2 ();
        obj.printReverseArray(nums);

        obj.PrintIndexAndValue(nums);

        obj.PrintFirsthalf(nums);

        obj.printAlternateFromstart(nums);

        obj.printAlternateFromEnd(nums);

        obj.printevenindexvalues(nums);

        obj.printoddindexvalues(nums);
        obj.printSrcondhalf(nums);

        obj.printGreaterThanGiven(nums,10);

        obj.printBetweengivenelements(nums,10,40);

    }
    
}
