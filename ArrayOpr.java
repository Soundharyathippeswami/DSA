 class ArrayOpr 
{//blueprint
    int array[];
    int length;
    int rightIndex;//size
public ArrayOpr()
{//decorate
    length=5;
    array =new int[length];
    rightIndex=0;
    

}
//Insert at end
public void insertAtEnd(int value)
{
    //Array null

    //Array is Full
    if(rightIndex==length)
    {
        System.out.println("Array is full");
        return ;
    }

    else
    {
        array[rightIndex]=value;
        rightIndex++;

    }


}
//detlete at end
public void deleteAtEnd(int value)
{
    
}
//Insert at start
public void insertAtStart(int value)
{
    System.out.println("Insert At Start");
    System.out.println();
    if(rightIndex==length)
    {
        System.out.println("Array is Full");
    }
    else
    {
        for(int i=rightIndex-1;i>=0;i--)
        {
            array[i+1]=array[i];
        }
        //insert
        array[0]=value;
        rightIndex++;//increase size as u have inserted


    }

}

public void insertAtAnyPosition( int position ,int value)
 {
    //edge case 1
    if(rightIndex==length)
    {

    System.out.println("Array is full");
        return;
     }
     //edge case-->2
     if(position < 0 ||position > rightIndex )
     {
     System.out.println("Invalid Position");
     return;


     }
    else
    {
        for(int i=rightIndex-1;i>=position;i--)
        {
            array[i+1]=array[i];

        }
        array[position]=value;
        rightIndex++;
        

    }

}
public void printElements()
{
        System.out.println("Index\tvalue");
        for(int i=0;i<length;i++)
        {
            System.out.println(i+"\t"+array[i]);
        }
        System.out.println("Size :"+rightIndex);

}
//=======deletion
            public void DeleteFromEnd()
            {
                if(rightIndex==0)
                {
                    System.out.println("Array is empty");

                }
                array[rightIndex-1]=0;
                rightIndex--;

            }
            public void DeleteFromStart()
            {
                if(rightIndex==0)
                {
                    System.out.println("Array is empty");
                    return;
                }
                //shift elements from index to 0

                for(int i=0; i<rightIndex-1; i++)
                {
                    array[i]=array[i+1];

                }
                rightIndex--;
                array[rightIndex]=0;
            }
            public void DeleteFromAnyPosition(int position)
            {
                if(rightIndex==0)
                {
                    System.out.println("Array is empty");
                    return;

                }
                if(position<0 ||position >=rightIndex)
                {
                    System.out.println("Invalid position");
                    return;

                }
                //shift
                for(int i=position; i<rightIndex;i++)
                {
                    array[i]=array[i+1];
                }
                rightIndex--;//we are reducing size(rightindex) becox we are redcing size 
                array[rightIndex]=0;

            }
            //print elemnets
            public void printElement()
            {
                System.out.println("index\tvalue");
                for(int i=0; i< length; i++)
                {
                    System.out.println(i+"\t"+ array[i]);
                    System.out.println();
                }
                }

















    public static void main(String[]args)
    {//object memory created
        ArrayOpr myArray=new ArrayOpr();
        System.out.println("initial Array");
        myArray.printElements();


        myArray.insertAtEnd(10);


        myArray.insertAtEnd(20);

        System.out.println("After inserting 10 and 20");

        myArray.printElements();

        myArray.insertAtStart(5);

        // myArray.insertAtStart(100);

        // myArray.insertAtStart(100);

        // myArray.insertAtStart(100);

        // myArray.insertAtStart(100);

        // myArray.insertAtStart(100);
        
        System.out.println("After inserting 5 at the start");

        myArray.printElements();

        //

        myArray.insertAtAnyPosition(4, 15);
        myArray.insertAtAnyPosition(3, 30);
        myArray.insertAtAnyPosition(2, 16);
         System.out.println("After inserting 2 position ");



       
        myArray.printElements();

        System.out.println("After inserting at inalid positions");
        myArray.insertAtAnyPosition(-1 ,10 );
        myArray.printElements();





       


    }
    
    
}
