public class StringLevel1 {
    //print char and acsii
static void PrintCharAscii()
{
    char ch = 'A';
    System.out.println(ch);
    System.out.println((int) (ch));
    System.out.println();
}


//assign a ASCII value to char
static void AssignAscii()
{
    char ch = 65;
    System.out.println(ch);
    System.out.println();
}


//print current and next char
static void PrintCurrentNextChar()
{
    char ch = 'A';
    System.out.println(ch);
    System.out.println((char)(ch+1));
}

//take and do decrement

static void printPrevious()
{
    char ch = 'C';
    System.out.println(ch);
    System.out.println((char)(ch-1));
}

//convert uppercase to lower
static void UppertoLower()
{
    char ch = 'A';
    System.out.println(ch);
    System.out.println((char)(ch+32));
}

//lower to upper
static void LowertoUpper()
{
     char ch = 'd';
    System.out.println(ch);
    System.out.println((char)(ch-32));
}


//ctreate char array print dfault values
static void CreateArray()
{
    char[] temp = new char[5];
    for(int i = 0; i < temp.length; i++)//without loop also we can print
    {
        System.out.println(temp[i]+" ");

    }

}

//create array and intialize and print
static void CreateArrayPrint()
{
    char ch[] = {'A', 'B','C'};
    for(int i = 0; i < ch.length; i++)
    {
        System.out.println(ch[i]);
    }

}

//find a length
static void getLength()
{
    char[] ch = {'a', 'b'};
    System.out.println(ch.length);
}

//ascii values stored as char

static void getCharElements()
{
    char[] ch = {65,66,67,68};
    for(int i = 0; i < ch.length; i++)
    {
        System.out.println(ch[i] +" ");
    }
}

//partial intialization
static  void  partialIntialization()
{
    char ch[] = new char[5];
    ch[0] = 'A';
    ch[1] = 'B';

    for(int i = 0; i < ch.length; i++)
    {
        System.out.println(i + "=>" + ch[i] + " ");
    }
}

//Strings

static void getString()
{
    String name = "Sindhu";
    System.out.println(name);
    System.out.println(name.length());

}

//print chracters at even indices

static void printCharEvenIndices()
{
    char ch[] = {'A', 'B', 'C', 'D', 'E', 'F'};
    for(int i = 0; i < ch.length; i++)
    {
        if(i % 2 == 0)
        {
            System.out.println(ch[i]);
        }
    }
}

//print ascii values of all letters in your name
static void printAsciiValueofName()
{
   char ch[] = {'S', 'I','N', 'D', 'H', 'U'};
   for(int i = 0; i < ch.length; i++)
   {
   System.out.println((int) ch[i]);
   }

   }

   //print ascii values of 0-9
   static  void printAsciiOfNumbers()
   {
    char[] ch = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};

    for(int i = 0; i < ch.length; i++)
    {
        System.out.println((int) i);
    }
   }

   //print first char of string
   static void printFirstChar()
   {
    String name = "Sindhu";
    for(int i = 0; i < name.length(); i++)
    {
        System.out.println(name.charAt(0));

    }
   }
   
   

    public static void main(String[] args) 
    {
        
        PrintCharAscii();

        AssignAscii();

        PrintCurrentNextChar();

        UppertoLower();
        printPrevious();
        LowertoUpper();
        CreateArray();
        CreateArrayPrint();
        getLength();
        System.out.println();
        getCharElements();
        System.out.println();
        partialIntialization();
        System.out.println();
        getString();

        System.out.println("even indices");
        printCharEvenIndices();
        System.out.println();
        System.out.println("ascii of name");
        printAsciiValueofName();
        System.out.println();
        System.out.println("ascii of numbers");
        printAsciiOfNumbers();

        System.out.println("first char in string");
        printFirstChar();




        
    }
    
}
    

