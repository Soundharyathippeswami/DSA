//Approch 3:leetcode 125
//Approch 3:Use string and two pointers
//tc:o(n)
//sc:o(n)




public class IspalindromeApproch3 
{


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
    //Test one string
    public static void testPalindrome(String input)
    {
        boolean answer=isPalindrome(input);
        System.out.println("Input"+input);
        System.out.println("Output"+answer);
    }

    public static boolean isPalindrome(String input)
    {
        input=input.toLowerCase();
        int left=0;
        int right=input.length()-1;


        while(left<right)
        {
            //ignore char from ryt
            while(left<right && !Character.isLetterOrDigit(input.charAt(left)))
            {
                left++;
                
            }
            while(left<right && !Character.isLetterOrDigit(input.charAt(right)))
            {
                right--;
            }
             //compare charecter
            if(input.charAt(left)!=(input.charAt(right)))
            {
                return false;
            }
            left++;
            right--;
        }

        //compare charecter
       

        //moveboth
       
        return true;

    }



    
}
