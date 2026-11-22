public class Approchesofproblems 
{
    //problem:leetcode 125
    //Approch 1:Reverse String
    //class used:String builder
    //Reason:less objects and therse is direct method to reversein string builder
    //time complexity:o(n)
    //space complexity o(n)
    public static void main(String[]args)
    {
        testPalindrome("Madam");
        testPalindrome("madam");
        testPalindrome("12321");
        testPalindrome("hello");
        testPalindrome("A man, a plan, a canal: Panama");
        testPalindrome("race a car");
        testPalindrome("A1@1a");

    }



    public static void testPalindrome(String input)
    {
        boolean answer=isPalindrome(input);

        System.out.println("Input"+input);
        System.out.println("Output"+answer);
    }


    public static boolean isPalindrome(String input)
    {
        //step 1 convert evrything to lower case
        input=input.toLowerCase();//madam

        //step 2:keep onlyletters and digits
        //ignore,spaces,comma,fullstop,colon etc

        String cleaned="";//new obj create

        for(int i=0;i<input.length();i++)
        {
            char currentCharecter=input.charAt(i);

            if(Character.isLetterOrDigit(currentCharecter));
            {
                cleaned=cleaned+currentCharecter;

            }

        }

        StringBuilder builder=new StringBuilder(cleaned);
        String reversed=builder.reverse().toString();

        return cleaned.equals(reversed);


    }

    
    
}
