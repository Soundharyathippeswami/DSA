
// Problem: LeetCode 125 - Valid Palindrome
// Approach 2: Build clean string using StringBuilder
// New concept: Avoid creating multiple String objects while cleaning
// Time Complexity: O(n)
// Space Complexity: O(n)

 class IspalindromeApproach2
{
    public static void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);

        System.out.println("Input: " + input);
        System.out.println("Output: " + answer);
        System.out.println();
    }

    public static boolean isPalindrome(String input)
    {
        // Step 1: Handle null input
        if(input == null)
        {
            return false;
        }

        // Step 2: Create an empty StringBuilder
        // It will store only letters and digits
        StringBuilder cleaned = new StringBuilder();

        // Step 3: Traverse the original string
        for(int i = 0; i < input.length(); i++)
        {
            // Get current character and convert to lowercase
            char currentCharacter =
                Character.toLowerCase(input.charAt(i));

            // Step 4: Keep only letters and digits
            // Ignore spaces, commas, full stops, colons, etc.
            if(Character.isLetterOrDigit(currentCharacter))
            {
                cleaned.append(currentCharacter);
            }
        }

        // Step 5: Initialize two pointers
        int left = 0;
        int right = cleaned.length() - 1;

        // Step 6: Compare characters from both ends
        while(left < right)
        {
            if(cleaned.charAt(left) != cleaned.charAt(right))
            {
                return false;
            }

            left++;
            right--;
        }

        // Step 7: If all characters match, it is a palindrome
        return true;
    }

    public static void main(String[] args)
    {
        testPalindrome("Madam");
        testPalindrome("madam");
        testPalindrome("12321");
        testPalindrome("hello");
        testPalindrome("A man, a plan, a canal: Panama");
        testPalindrome("race a car");
        testPalindrome("A1@1a");
    }
}

