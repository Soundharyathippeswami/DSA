
public class StringLevel2 
{
//print vowels present5 in your name
static  void  printVowels()
{
    char[] ch = {'S', 'i', 'n', 'd', 'h','u'};
    int count = 0;
    for(int i = 0; i < ch.length; i++)
    {
        if( ch[i] == 'A' ||  
            ch[i] == 'E' || 
            ch[i] == 'O' || 
            ch[i] == 'I' ||
            ch[i] == 'U' || 
            ch[i] == 'a' ||
            ch[i] == 'e' || 
            ch[i] == 'i' ||
            ch[i] == 'o' || 
            ch[i] == 'u'  )
        {
            count ++;
        }
    }

        System.out.println("vowel count:" + count);
    }
    //using string

    static void CountVowelsString()
    {
        String name = "Sindhu";
        int count  = 0;

        for(int i = 0; i < name.length(); i++)
        {
            char ch = name.charAt(i);
            
            if(ch == 'A' ||  
               ch == 'E' || 
               ch == 'O' || 
               ch == 'I' ||
               ch == 'U' || 
               ch == 'a' ||
               ch == 'e' || 
               ch == 'i' ||
               ch == 'o' || 
               ch == 'u'  )
               {
        
            count ++;
               }
        }
        System.out.println("Vowel count string:" + count);
    }

    //consonents -- home work


    //count uppercase letters in char array
    static  void  getCountOfUppercase()
    {
        char[] ch = {'S', 'i', 'n', 'd', 'h','u'};
        int count = 0;
        for(int i = 0; i < ch.length; i++)
        {
            if(ch[i] >= 'A' && ch[i] <= 'Z')
            {
                count++;
            }
        }

        System.out.println("Count Uppercase: " + count);
    }


    //print uppercase using string
    static  void CountUppercaseString()
    {
        String name = "SIndhu";
        int count = 0;
        for(int i = 0; i < name.length(); i++)
        {
            char ch = name.charAt(i);

            if(ch >= 'A' && ch <= 'Z')
            {
                count++;
            }

        }
        System.out.println("Count uppercase string:" + count);
    }
//lowercase -- home work


//count digits in a string
static  void getCountOfDigits()
{
    String name = "A1b2C3D56";
    int count = 0;
    for(int i = 0; i < name.length(); i++)
    {
        char ch = name.charAt(i);

        if(ch >= '0' && ch <= '9')
        {
            count++;
        }
    }

    System.out.println("Count digitS: " + count);
}


//count digits in char array
static  void countDigitsInCharArray()
{
    char[] ch = {'A', '1', 'B', '3', '4'};
    int count = 0;
    for(int i = 0; i < ch.length; i++)
    {
        if(ch[i] >= '0' && ch[i] <= '9')
        {
            count++;
        }
    }
    System.out.println("Count digits in cgar array:" + count);
}


//count special charecters
static  void getCountofSpecialChars()
{
    char [] ch = { 'A', '$', '3', '*', '$'};
    int count  = 0;
    for(int i = 0; i <ch.length; i++)
    {
        if(!((ch[i] >= 'A' && ch[i] <='Z') ||  (ch[i] >= 'a' && ch[i] <= 'z' ) || (ch[i] >= '0' && ch[i] <= '9')))
        {
            count++;
        }
    }
    System.out.println("Count special chars: " + count);
}

//count special chars using string
static void  Countcharsinstring()
{
    String str = "A@3%^*6";
    int count = 0;
    for(int i = 0; i < str.length(); i++)
    {
        char ch = str.charAt(i);
        if(! ((ch >= 'A' && ch <='Z') || (ch >= 'a' && ch <= 'z' ) || ( ch >= '0' && ch <= '9')))
        {
            count++;
        }

    }
    System.out.println("count spl chars in string:" + count);
}

//serach an letter 
static  void isLetterPresent()
{
    char[] ch = {'J', 'V', 'A', 'O'};
    boolean res = false;
    char key = 'O';
    for(int i = 0 ; i < ch.length; i++)
    {
        if(key == ch[i])
        {
            res = true;
        }
        else
        {
            res = false;
        }

    }
    System.out.println("Is letter prsent:" + res);
}

//check letter present in string

static  void isLetterPresentinstring()

{
    String str = "JAVAA";
    char key = 'O';
    boolean res = false; 

    for(int i = 0; i < str.length(); i++)
    {
        char ch = str.charAt(i);
        if(key ==  ch)
        {
            res = true;
        }
        else
        {
            res = false;
        }

    }

System.out.println("Is letter present in String: " + res);
}

//count char occurrances

static void CountCharOccurances()
{
    char []  ch = {'J', 'A' , 'V', 'A'};
    char key = 'A';
    int count = 0;
    for(int i = 0; i < ch.length; i++)
    {
        if( key == ch[i])
        {
            count++;
        }
    }
    System.out.println("count occurrences:" + count);
    }
//count char occurances in string

static  void CountCharOccurancesinString()
{
    String str = "JAVAA";
    char key = 'A';
    int count = 0; 

    for(int i = 0; i < str.length(); i++)
    {
        char ch = str.charAt(i);
        if(key == ch)
        {
            count++;
        }
    }
    System.out.println("Count occurances in string:" + count);
}
    static void LargestCharecter()
    {
        //String str="Soundharya";
        char[] ch={'s','o','u'};
        char largest=ch[0];//ch.charAt();
        for(int i=1;i<ch.length;i++)
        {
            if(ch[i]>largest)
            {
                largest=ch[i];
            }
        }
        System.out.print("Char largset value:"+largest);


    }
    // static void ReplacecharWithStar()
    // {
    //     char[] ch={'s','o','u'};

    // }
    //reverse char array
    static void revCharArray()
    {
        char[] ch={'J','a','v','a'};
        int left=0;
        int right=ch.length-1;
        while(left<right)
        {
            char temp=ch[left];
            ch[left]=ch[right];
            ch[right]=temp;
            left++;
            right--;
        }
        System.out.println("After swap:");
        for(char name:ch)
        {
            System.out.print(name);

        }
    }

    //reverse String
    static void ReverseString()
    {
        String name="Soundharya";
        String answer="";
        for(int i=name.length()-1;i>=0;i--)
        {
            answer=answer+name.charAt(i);//concat
        }
        System.out.println("After concat:"+answer);
    }
    //string 
    public static void lengthofLastword()
    {
    String sentence="hello world";
    int count=0;
    int i=sentence.length()-1;
    while(i>=0 && sentence.charAt(i)==' ')
    {
        i--;
    }
    while(i>=0 && sentence.charAt(i)!= ' ')
    {
        count++;
        i--;

    }
    System.out.println("lengthofWord:"+count);


    }
    //reverse
    public static void reverseWords()
    {
        char[] sentence={'L','e','t','\'','s',' ','c','o','d','e'};
        int start=0;
        for(int end=0;end<=sentence.length;end++)
        {
            if(end==sentence.length || sentence[end]==' ')
            {
                int left=start;
                int right=end-1;
                while(left<right)
                {
                    char temp=sentence[left];
                    sentence[left]=sentence[right];
                    sentence[right]=temp;

                    left++;
                    right--;
                }
                start=end+1;
            }
        }
        System.out.println("After swap");
        for(Object ch:sentence)
        {
            System.out.print(ch);
        }
    }

    //length of word
    public static void Lengthofword()
    {
        String[] sentences={"I love Java","Java is very Easy"," i love dsa"};
        int maxWords=0;
        for(int i=0;i<sentences.length;i++)
        {
            int word=1;
            for(int j=0;j<sentences[i].length();j++)
            {
                if(sentences[i].charAt(j)==' ')
                {
                    word++;
                }

            }
            if(word>maxWords)
            {
                maxWords=word;
            }

        }
        System.out.println(maxWords);

    }

    //in bult methods

    //to char array
    //covert string into array
    //Need=As string are immutable we were in need of conv to char array
    //syntax=char[]arrstr.charArray();
    public static void demoToChararray()
    {
        String name="Algo";
        char []arr=name.toCharArray();
        System.out.println("Original array:"+name);
        System.out.println("Char Array");

        for(char ch:arr)
        {
            System.out.println(ch+"");
        }
    }

    //compare two strings exact equality-->equals();
    //actually equals compare the contents
    //syntax:str1.equals(str2)
    //equals even see case sensitive too

    public static void demoEquals()
    {
        String str1="soundharya";
        String str2="Soundharya";
        String str3="Soundharya";
        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));
        System.out.println(str2.equals(str3));

    }

    //equals ignore case--compare two strings but wont consider case sensitive letters
    //syntax:str1.equalsIgnoreCase(str2)
     public static void demoEqualsIgnore()
    {
        String str1="soundharya";
        String str2="Soundharya";
        String str3="Soundharya";
        System.out.println(str1.equalsIgnoreCase(str2));
        System.out.println(str1.equalsIgnoreCase(str3));
        System.out.println(str2.equalsIgnoreCase(str3));

    }

    //compare to--compares string lexicoGraphically
    //return :0--if strings are equal
    //<0--if first string comes before second
    //>0 --if first string comes after second
    //comparision i based on unicode
    //syntax:str1.compareTo(str2)
     public static void demoCompareto()
    {
        String str1="Apple";
        String str2="Bannana";
        String str3="Apple";
        String str4="App";

        System.out.println(str1.compareTo(str2));
        System.out.println(str1.compareTo(str3));
        System.out.println(str2.compareTo(str3));
        System.out.println(str1.compareTo(str4));
        System.out.println(str2.compareTo(str4));
        System.out.println(str3.compareTo(str4));

    }
    //comparetoignore
    public static void demoComparetoignore()
    {
        String str1="Apple";
        String str2="Bannana";
        String str3="apple";
        String str4="app";
        System.out.println(str1.compareToIgnoreCase(str2));
        System.out.println(str1.compareToIgnoreCase(str3));
        System.out.println(str2.compareToIgnoreCase(str3));
        System.out.println(str1.compareToIgnoreCase(str4));
        System.out.println(str2.compareToIgnoreCase(str4));
        System.out.println(str3.compareToIgnoreCase(str4));

    }
    //searching methods
    //contains==checks if the styring contain another string
    //return type boolean
    //used:search ,check domain name
    //syntax=string.contains("text")
    public static void demoContains()
    {
        String sentence="Java Python pop";
        System.out.println(sentence.contains("Python"));
        System.out.println(sentence.contains("cpp"));

       

    }

    //trim==removes leading spaces and trailing spaces only
    //does not remove spaces between words
    //return type=string
    //used user input,reading file,database value
    public static void demoTrim()
    {
        String str="   Java  progamming  ";
        System.out.println(str.trim());
    }

    //split breaks the string into spaces
    //return type string 
    //used where csv file,sentences,names,tokenization
    //separator is removed
    public static void demoSplit()
    {
        String str="Java python c cpp";
        String []words=str.split(" ");
        for(String word: words)//result is array so we need loop
        {
            System.out.println(word);
        }
        System.out.println();
    }

    //substring(begin)-->returns charecters from begin till end
    public static void demoSubstring()
    {
        String str="Programming";
        System.out.println(str.substring(3));
    }

    //substring begin,end-->return charecter within the range
    public static void demoSubstringBeginEnd()
    {
        String str="Programming";
        System.out.println(str.substring(3,7));
    }

    //indexof-->returns first occurance if found ,if not then return -1
    //used-->searching,parsing,validation
    public static void demoindexof()//parametar-->char
    {
        String name="Java";
        System.out.println(name.indexOf(1));
    }

    //valueof-->any primitive data will converts into string-->overloaded method-->int ,char,double,boolean,float
    //where-->concatination,display,file writing
    
    public static void demoValueof()
    {
        int number=100;
        String str=String.valueOf(number);
        System.out.println(str);
    }

    //regular expression-->dot everything except new line only single chars
    //dot-->letters,chars,special charecter,numbers,except newline

    //
    public static void demoMatches()
    {
        String str="a";
        String ss="ab";
        System.out.println(str.matches("."));
        System.out.println(ss.matches("."));
    }

    public static void DemoMatch()
    {
        String str="xz";
        System.out.println(str.matches(str));
    }






    public static void main(String[] args) 
    {
        printVowels();
        System.out.println();
        CountVowelsString();
        System.out.println();
        getCountOfUppercase();
        System.out.println();
        CountUppercaseString();
        System.out.println();
        getCountOfDigits();
        System.out.println();
        countDigitsInCharArray();
        System.out.println();
        getCountofSpecialChars();
        System.out.println();
        Countcharsinstring();
        System.out.println();
        isLetterPresent();
        System.out.println();
        isLetterPresentinstring();
        System.out.println();
        CountCharOccurances();
        System.out.println();
        CountCharOccurancesinString();
        System.out.println();
        LargestCharecter();
        System.out.println();
        revCharArray();
        System.out.println();
        ReverseString();
        System.out.println();
        lengthofLastword();
        System.out.println();
        reverseWords();
        System.out.println();
        Lengthofword();
        System.out.println();
         demoToChararray();
         System.out.println();
         demoEquals();
         System.out.println();
         demoCompareto();
         System.out.println();
         demoComparetoignore();
         System.out.println();
         demoContains();
         System.out.println();
         demoTrim();
         System.out.println();
         demoSplit();
         System.out.println();
         demoSubstring();
         System.out.println();
         demoindexof();
         System.out.println();
         demoValueof();
         System.out.println();
         demoMatches();


    

        
    }
                                                                                                                                                              
}

    

