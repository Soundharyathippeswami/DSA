//decode compressed string
//input:a3b4c2
//output:aaabbbbcc
//use:Stringbuilder+parsing
//Tc:
//Sc:




public class DecodecompressedString 
{
    public static void main(String[]args)
    {
        testDecode("a3b4c2");
        testDecode("x1y5");
        testDecode("m2n3");


    }

    //testmethod

    public static void testDecode(String input)
    {
        System.out.println("Input :"+input);
        System.out.println("result:"+decode(input));
    }

    //logic
    public static String decode(String input)
    {
        StringBuilder answer=new StringBuilder();//16 spaces

        for(int i=0;i<input.length();i=i+2)
        {
            char currentCharecter=input.charAt(i);

            //readdigit
            int number=input.charAt(i+1)-'0';//parsing--convert one format to another
            //int number='3'-'0'=3
            //int number=51-48=3

            //append
            for(int count=1;count<number;count++)
            {
                answer.append(answer,count,currentCharecter);
            }
        }
        return answer.toString();

    }
}
