public class MetacharQuantifiers {
    public static void main(String[]args)
    {
        checkDigit();
        System.out.println();
        checkWord();
        System.out.println();
        checkNonDigits();
        System.out.println();
        checkNonSpace();
        System.out.println();
        checkSpace();
        System.out.println();
        checkWord();
        System.out.println();

    }

    public static void checkDigit()
    {
        String str="8";
        System.out.println(str.matches("\\d"));//extra variable
        System.out.println("A".matches("\\d"));

    }
    //2 matches one word charecters

    //equal to a-z and 0-9,A-Z
    public static void checkWord()
    {
        System.out.println("a".matches("\\w"));
        System.out.println("9".matches("\\w"));
        System.out.println("@".matches("\\w"));
        System.out.println("_".matches("\\w"));
        System.out.println(" ".matches("\\w"));


    }

    //3.matches anything except digits
    public static void checkNonDigits()
    {
        System.out.println("A".matches("\\D"));
        System.out.println("1".matches("\\D"));
    }

    //4
    public static void checkSpace()
    {
        System.out.println(" ".matches("\\s"));
        System.out.println(".".matches("\\s"));

    }
    //5
    public static void checkNonSpace()
    {
        System.out.println(" ".matches("\\S"));
        System.out.println(".".matches("\\S"));

    }

    //6
    public static void checkNonWord()
    {
        System.out.println("as".matches("\\W"));
        System.out.println(".".matches("\\W"));
    }

    //quantifiers method
    //1) star method
    public static void starQuant()
    {
        String s1="abcbbaac";
        String s2=" ";
        String s3="ab7";
        System.out.println(s1.matches("[abc]*"));
        System.out.println(s2.matches("[abc]*"));
        System.out.println(s3.matches("[abc]*"));

    }
    //2 plus operator
    public static void PlusQuant()
    {
        String s1="abc";
        String s2="";
        String s3="aabbcc";
        System.out.println(s1.matches("[abc]+"));
        System.out.println(s2.matches("[abc]+"));
        System.out.println(s3.matches("[abc]+"));

    }

    //exact count
    public static void exactcountQuant()
    {
        String s1="abc";
        String s2="ab";
        String s3="abcd";
        System.out.println(s1.matches("[abc]{3}"));
        System.out.println(s2.matches("[abc]{3}"));
        System.out.println(s3.matches("[abc]{3}"));
    }

    //{min ,max}
    public static void minMaxQuant()
    {
        String s1="abccba";
        String s2="ab";
        String s3="abccbaaa";
        System.out.println(s1.matches("[abc]{3,7}"));
        System.out.println(s2.matches("[abc]{3,7}"));
        System.out.println(s3.matches("[abc]{3,7}"));
    }


    //? --or 1
    public static void qnMarkQuant()
    {
        String s1="ac";
        String s2="abc";
        String s3="abbc";
        System.out.println(s1.matches("ab?c"));
        System.out.println(s2.matches("ab?c"));
        System.out.println(s3.matches("ab?c"));
    }
    
}
