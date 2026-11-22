 class Traversal 
{
    static void printLeftToright(int nums[])
    {
        if(nums==null||nums.length==0||nums.length==1)
        {
            System.out.println("enter full array elemnets");
            return;
        }
        System.out.println("left to right");
        System.out.println();
        for(int i=0;i<nums.length;i++)
        {
        System.out.print(" -->"+nums[i]);
        }
        System.out.println();
     

    }
    
    static void printRightToLeft(int nums[])
    {
        if(nums==null||nums.length==0||nums.length==1)
        {
            System.out.println("enter full array elemnets");
        }
        System.out.println();
        System.out.println("Right to left");
        System.out.println();
       for(int i=nums.length-1;i>=0;i--)
        {

            System.out.print("-->"+nums[i]);
        }
        System.out.println();
    }


    static void printoutsidetomiddle(int nums[])
    {
        if(nums==null||nums.length==0||nums.length==1)
        {
            System.out.println("enter full array elemnets");
        }
        System.out.println();
        System.out.println("Both sides to middle");
        System.out.println();
        int leftindex=0;
        int rightindex=nums.length-1;
        for(;leftindex<=rightindex;leftindex++)
        {
            
           
            System.out.print("-->"+nums[leftindex]+"-->"+nums[rightindex]);
            rightindex--;
                
        }
        System.out.println();
     }

     static void printmiddletooutside(int nums[])
     {
        if(nums==null||nums.length==0||nums.length==1)
        {
            System.out.println("enter full array elemnets");
        }
        System.out.println();
        System.out.println("middle to both sides");
        System.out.println();
        int middle=(nums.length-1)/2;
        int leftindex=middle;
        int rightindex=middle+1;
        for(; leftindex>=0 &&rightindex<nums.length ;)
        {
            System.out.print("-->"+nums[leftindex]+"-->"+nums[rightindex]);
            leftindex--;
            rightindex++;
        }
            
}
public static void main(String[]args)
    {
        int  nums[]={10,20,30,40,50,60,70,80,90,100};
        printLeftToright(nums);
        printRightToLeft(nums);
        printoutsidetomiddle(nums);
        printmiddletooutside(nums);



    }
    
}
