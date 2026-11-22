public class StringBuilderBuffer 
{
    public static void main(String[] args) {
        demoAppend();
        System.out.println();
        demoInsert();
        System.out.println();
        demoDelete();
        System.out.println();
        demoReplace();
        System.out.println();
        demoReverse();
        System.out.println();
        demoCapacity();
        System.out.println();
        demoSetCharAt();
        System.out.println();
        demoSetLength();
        System.out.println();
        demoStringBufferMethod();

        
    }
    //append adds text to the end
    public static void demoAppend()
    {
        StringBuilder sb=new StringBuilder("Java");
        sb.append("Programming");
        System.out.println(sb);

    }

    //insert
    public static void demoInsert()
    {
        StringBuilder sb=new StringBuilder("Jva");
        sb.insert(1,"a");
        System.out.println(sb);


    }
    //delete
    public static void demoDelete()
    {
        StringBuilder sb=new StringBuilder("Java programming");
        sb.delete(4,16);
        System.out.println(sb);


    }
    public static void demoReplace()
    {
        StringBuilder sb=new StringBuilder("Java project");
        sb.replace(4,16,"Programming");
        System.out.println(sb);


    }
    public static void demoReverse()
    {
        StringBuilder sb=new StringBuilder("avaJ");
        sb.reverse();
        System.out.println(sb);


    }
    public static void demoCapacity()
    {
     
        StringBuilder sb=new StringBuilder("Java");
        sb.capacity();
        System.out.println(sb);


    
    }
    //ensure capacity--hw

    public static void demoSetCharAt()
    {
     
        StringBuilder sb=new StringBuilder("Java");
        sb.setCharAt(1,'K');
        System.out.println(sb);


    }

    public static void demoSetLength()
    {
      
        StringBuilder sb=new StringBuilder("Java");
        sb.setLength(7);
        System.out.println(sb);


    
    }
    //10-substring
    //11 to string
    //String buffer--same methods are available in stringbuffer too

    //1 difference:threadsafeSynchronized

    public static void demoStringBufferMethod()
    {
        StringBuffer sb=new StringBuffer("Java");
        sb.append("Programming");
        sb.reverse();//reverseafter append
        System.out.println(sb);
    }
    


    
}
