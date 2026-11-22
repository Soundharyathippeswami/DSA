 import java.util.Arrays;
 class charArrayqns {





    // Q1. Count vowels and consonants
    // Steps:
    // 1. Initialize vowels and consonants to 0.
    // 2. Traverse the character array.
    // 3. Convert each character to lowercase.
    // 4. Check whether it is an alphabet.
    // 5. If vowel, increment vowels; otherwise increment consonants.
    // 6. Return both counts in an integer array.

    static int[] countVowelsAndConsonants(char[] arr)
    {
        int vowels = 0;
        int consonants = 0;

        if(arr == null)
            return new int[]{0, 0};

        for(int i = 0; i < arr.length; i++)
        {
            char ch = Character.toLowerCase(arr[i]);

            if(ch >= 'a' && ch <= 'z')
            {
                if(ch == 'a' || ch == 'e' || ch == 'i' ||
                   ch == 'o' || ch == 'u')
                    vowels++;
                else
                    consonants++;
            }
        }

        return new int[]{vowels, consonants};
    }


    // Q2. Count occurrences of a given character
    // Steps:
    // 1. Initialize count to 0.
    // 2. Traverse the array.
    // 3. Compare each character with the target.
    // 4. If equal, increment count.
    // 5. Return count.

    static int countCharacter(char[] arr, char target)
    {
        int count = 0;

        if(arr == null)
            return 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == target)
                count++;
        }

        return count;
    }


    // Q3. Convert every letter into uppercase
    // Steps:
    // 1. Create a new character array of the same length.
    // 2. Traverse the original array.
    // 3. Convert every character into uppercase.
    // 4. Store it in the result array.
    // 5. Return the result array.

    static char[] convertToUpperCase(char[] arr)
    {
        if(arr == null)
            return new char[0];

        char[] result = new char[arr.length];

        for(int i = 0; i < arr.length; i++)
        {
            result[i] = Character.toUpperCase(arr[i]);
        }

        return result;
    }


    // Q4. Check whether the array contains at least one digit
    // Steps:
    // 1. Traverse the array.
    // 2. Check whether the character is between '0' and '9'.
    // 3. If found, immediately return true.
    // 4. If the loop finishes without finding a digit, return false.

    static boolean containsDigit(char[] arr)
    {
        if(arr == null)
            return false;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] >= '0' && arr[i] <= '9')
                return true;
        }

        return false;
    }


    // Q5. Return first and last characters
    // Steps:
    // 1. Check whether the array is empty.
    // 2. Create a new array of size 2.
    // 3. Store the first character at index 0.
    // 4. Store the last character at index 1.
    // 5. Return the result array.

    static char[] firstAndLast(char[] arr)
    {
        if(arr == null || arr.length == 0)
            return new char[0];

        char[] result = new char[2];

        result[0] = arr[0];
        result[1] = arr[arr.length - 1];

        return result;
    }


    // Q6. Count capital letters
    // Steps:
    // 1. Initialize count to 0.
    // 2. Traverse the array.
    // 3. Check whether each character is uppercase.
    // 4. If uppercase, increment count.
    // 5. Return count.

    static int countCapitalLetters(char[] arr)
    {
        int count = 0;

        if(arr == null)
            return 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(Character.isUpperCase(arr[i]))
                count++;
        }

        return count;
    }


    // Q7. Password validation
    // Steps:
    // 1. Check whether array length is at least 8.
    // 2. If not, return false.
    // 3. Traverse the array.
    // 4. Check whether at least one digit exists.
    // 5. If found, return true.
    // 6. Otherwise return false.

    static boolean validatePassword(char[] arr)
    {
        if(arr == null || arr.length < 8)
            return false;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] >= '0' && arr[i] <= '9')
                return true;
        }

        return false;
    }


    // Q8. Replace spaces with underscores
    // Steps:
    // 1. Create a new array of the same length.
    // 2. Traverse the original array.
    // 3. If the character is a space, store '_'.
    // 4. Otherwise store the original character.
    // 5. Return the result array.

    static char[] replaceSpaces(char[] arr)
    {
        if(arr == null)
            return new char[0];

        char[] result = new char[arr.length];

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == ' ')
                result[i] = '_';
            else
                result[i] = arr[i];
        }

        return result;
    }


    // Q9. Count the number of words
    // Steps:
    // 1. Initialize count to 0.
    // 2. Traverse the array.
    // 3. Check whether the current character is not a space.
    // 4. Check whether it is the first character OR
    //    the previous character is a space.
    // 5. If both conditions are true, increment count.
    // 6. Return count.

    static int countWords(char[] arr)
    {
        if(arr == null || arr.length == 0)
            return 0;

        int count = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] != ' ' &&
               (i == 0 || arr[i - 1] == ' '))
            {
                count++;
            }
        }

        return count;
    }


    // Q10. Return initials of a full name in uppercase
    // Steps:
    // 1. Create a result array of the same length.
    // 2. Initialize write index j = 0.
    // 3. Traverse the original array using i.
    // 4. Find the first character and characters after spaces.
    // 5. Convert them into uppercase.
    // 6. Store them using result[j].
    // 7. Increment j.
    // 8. Return only the filled portion using Arrays.copyOf().

    static char[] getInitials(char[] arr)
    {
        if(arr == null || arr.length == 0)
            return new char[0];

        char[] result = new char[arr.length];
        int j = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] != ' ' &&
               (i == 0 || arr[i - 1] == ' '))
            {
                result[j] = Character.toUpperCase(arr[i]);
                j++;
            }
        }

        return Arrays.copyOf(result, j);
    }


    // Q11. Remove all vowels
    // Steps:
    // 1. Create a result array of the same length.
    // 2. Initialize write index j = 0.
    // 3. Traverse the original array using i.
    // 4. Convert current character into lowercase.
    // 5. Check whether it is NOT a vowel.
    // 6. If not a vowel, store it in result[j].
    // 7. Increment j.
    // 8. Return only the filled portion.

    static char[] removeVowels(char[] arr)
    {
        if(arr == null || arr.length == 0)
            return new char[0];

        char[] result = new char[arr.length];
        int j = 0;

        for(int i = 0; i < arr.length; i++)
        {
            char ch = Character.toLowerCase(arr[i]);

            if(ch != 'a' && ch != 'e' && ch != 'i' &&
               ch != 'o' && ch != 'u')
            {
                result[j] = arr[i];
                j++;
            }
        }

        return Arrays.copyOf(result, j);
    }


    // Q12. Find the alphabetically last character
    // Steps:
    // 1. Assume the first character is maximum.
    // 2. Start traversal from index 1.
    // 3. Compare each character with max.
    // 4. If current character is greater, update max.
    // 5. Return max.

    static char findLastAlphabetically(char[] arr)
    {
        if(arr == null || arr.length == 0)
            return '\0';

        char max = arr[0];

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > max)
                max = arr[i];
        }

        return max;
    }


    // Q13. Count students who got grade A
    // Steps:
    // 1. Initialize count to 0.
    // 2. Traverse the array.
    // 3. Check whether current character is 'A'.
    // 4. If equal, increment count.
    // 5. Return count.

    static int countGradeA(char[] arr)
    {
        int count = 0;

        if(arr == null)
            return 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 'A')
                count++;
        }

        return count;
    }


    // Q14. Sum all digit characters and ignore letters
    // Steps:
    // 1. Initialize sum to 0.
    // 2. Traverse the array.
    // 3. Check whether current character is a digit.
    // 4. Convert character into integer using ch - '0'.
    // 5. Add the digit to sum.
    // 6. Return sum.

    static int sumOfDigits(char[] arr)
    {
        int sum = 0;

        if(arr == null)
            return 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] >= '0' && arr[i] <= '9')
            {
                sum = sum + (arr[i] - '0');
            }
        }

        return sum;
    }


    // Q15. Count traffic signal colours
    // Steps:
    // 1. Initialize red, green and yellow counters to 0.
    // 2. Traverse the array.
    // 3. If character is 'R', increment red.
    // 4. If character is 'G', increment green.
    // 5. If character is 'Y', increment yellow.
    // 6. Return all three counts in an array.

    static int[] countTrafficSignals(char[] arr)
    {
        int red = 0;
        int green = 0;
        int yellow = 0;

        if(arr == null)
            return new int[]{0, 0, 0};

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 'R')
                red++;
            else if(arr[i] == 'G')
                green++;
            else if(arr[i] == 'Y')
                yellow++;
        }

        return new int[]{red, green, yellow};
    }


    // Q16. Validate mobile number
    // Steps:
    // 1. Check whether array length is exactly 10.
    // 2. If not, return false.
    // 3. Traverse every character.
    // 4. Check whether each character is a digit.
    // 5. If any character is not a digit, return false.
    // 6. If all characters are digits, return true.

    static boolean validateMobileNumber(char[] arr)
    {
        if(arr == null || arr.length != 10)
            return false;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < '0' || arr[i] > '9')
                return false;
        }

        return true;
    }


    // Q17. Move every letter one step forward
    // Steps:
    // 1. Create a new array of the same length.
    // 2. Traverse the original array.
    // 3. If character is 'z', replace it with 'a'.
    // 4. If character is 'Z', replace it with 'A'.
    // 5. Otherwise increase the character by 1.
    // 6. Preserve non-alphabet characters.
    // 7. Return the result array.

    static char[] moveLettersForward(char[] arr)
    {
        if(arr == null)
            return new char[0];

        char[] result = new char[arr.length];

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 'z')
                result[i] = 'a';
            else if(arr[i] == 'Z')
                result[i] = 'A';
            else if((arr[i] >= 'a' && arr[i] < 'z') ||
                    (arr[i] >= 'A' && arr[i] < 'Z'))
                result[i] = (char)(arr[i] + 1);
            else
                result[i] = arr[i];
        }

        return result;
    }


    // Q18. Find all indexes where a character appears
    // Steps:
    // 1. Create an integer result array of the same length.
    // 2. Initialize write index j = 0.
    // 3. Traverse the original array using i.
    // 4. Compare each character with target.
    // 5. If equal, store index i in result[j].
    // 6. Increment j.
    // 7. Return only the filled portion.

    static int[] findCharacterIndexes(char[] arr, char target)
    {
        if(arr == null || arr.length == 0)
            return new int[0];

        int[] result = new int[arr.length];
        int j = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == target)
            {
                result[j] = i;
                j++;
            }
        }

        return Arrays.copyOf(result, j);
    }


    // Q19. Check whether a word is a palindrome
    // Steps:
    // 1. Initialize left = 0.
    // 2. Initialize right = arr.length - 1.
    // 3. Compare arr[left] and arr[right].
    // 4. If they are different, return false.
    // 5. Increment left and decrement right.
    // 6. Continue until left is not less than right.
    // 7. Return true.

    static boolean isPalindrome(char[] arr)
    {
        if(arr == null)
            return false;

        int left = 0;
        int right = arr.length - 1;

        while(left < right)
        {
            if(arr[left] != arr[right])
                return false;

            left++;
            right--;
        }

        return true;
    }


    // Q20. Count same characters at the same positions
    // Steps:
    // 1. Check whether both arrays have equal lengths.
    // 2. Initialize count = 0.
    // 3. Traverse both arrays using the same index i.
    // 4. Compare arr1[i] and arr2[i].
    // 5. If equal, increment count.
    // 6. Return count.

    static int countSamePositions(char[] arr1, char[] arr2)
    {
        if(arr1 == null || arr2 == null)
            return 0;

        if(arr1.length != arr2.length)
            return 0;

        int count = 0;

        for(int i = 0; i < arr1.length; i++)
        {
            if(arr1[i] == arr2[i])
                count++;
        }

        return count;
    }


    // Q21. Calculate quiz score
    // Steps:
    // 1. Check whether both arrays have equal lengths.
    // 2. Initialize score = 0.
    // 3. Traverse both arrays using the same index.
    // 4. Compare student's answer with answer key.
    // 5. If equal, increment score.
    // 6. Return score.

    static int calculateScore(char[] answers, char[] key)
    {
        if(answers == null || key == null)
            return 0;

        if(answers.length != key.length)
            return 0;

        int score = 0;

        for(int i = 0; i < answers.length; i++)
        {
            if(answers[i] == key[i])
                score++;
        }

        return score;
    }


    // Q22. Return characters in first array not present in second array
    // Steps:
    // 1. Create a result array of the first array's length.
    // 2. Initialize write index j = 0.
    // 3. Traverse the first array using i.
    // 4. Initialize found = false for each character.
    // 5. Search the second array using another loop k.
    // 6. If a match is found, set found = true and break.
    // 7. If not found, store arr1[i] in result[j].
    // 8. Increment j.
    // 9. Return only the filled portion.

    static char[] findDifference(char[] arr1, char[] arr2)
    {
        if(arr1 == null)
            return new char[0];

        if(arr2 == null)
            return arr1.clone();

        char[] result = new char[arr1.length];
        int j = 0;

        for(int i = 0; i < arr1.length; i++)
        {
            boolean found = false;

            for(int k = 0; k < arr2.length; k++)
            {
                if(arr1[i] == arr2[k])
                {
                    found = true;
                    break;
                }
            }

            if(!found)
            {
                result[j] = arr1[i];
                j++;
            }
        }

        return Arrays.copyOf(result, j);
    }


    // Q23. Combine first name and last name with a space
    // Steps:
    // 1. Calculate total length of both arrays + 1 space.
    // 2. Create a new result array.
    // 3. Copy first name into result.
    // 4. Insert a space after first name.
    // 5. Copy last name after the space.
    // 6. Return the result array.

    static char[] combineNames(char[] first, char[] last)
    {
        if(first == null)
            first = new char[0];

        if(last == null)
            last = new char[0];

        char[] result =
            new char[first.length + last.length + 1];

        int j = 0;

        for(int i = 0; i < first.length; i++)
        {
            result[j] = first[i];
            j++;
        }

        result[j] = ' ';
        j++;

        for(int i = 0; i < last.length; i++)
        {
            result[j] = last[i];
            j++;
        }

        return result;
    }


    // Q24. Check whether two arrays are anagrams
    // Steps:
    // 1. Check whether both arrays have equal lengths.
    // 2. Create a frequency array.
    // 3. Traverse the first array and increase character frequencies.
    // 4. Traverse the second array and decrease character frequencies.
    // 5. Traverse the frequency array.
    // 6. If any frequency is not zero, return false.
    // 7. Otherwise return true.

    static boolean areAnagrams(char[] arr1, char[] arr2)
    {
        if(arr1 == null || arr2 == null)
            return arr1 == arr2;

        if(arr1.length != arr2.length)
            return false;

        int[] frequency = new int[65536];

        for(int i = 0; i < arr1.length; i++)
        {
            frequency[arr1[i]]++;
        }

        for(int i = 0; i < arr2.length; i++)
        {
            frequency[arr2[i]]--;
        }

        for(int i = 0; i < frequency.length; i++)
        {
            if(frequency[i] != 0)
                return false;
        }

        return true;
    }


    // Q25. Find candidate with the most votes
    // Steps:
    // 1. Initialize votesA = 0 and votesB = 0.
    // 2. Traverse booth1 and count A and B votes.
    // 3. Traverse booth2 and count A and B votes.
    // 4. Traverse booth3 and count A and B votes.
    // 5. Compare both vote counts.
    // 6. Return A if A has more votes.
    // 7. Return B if B has more votes.
    // 8. Return T if both have equal votes.

    static char findWinner(char[] booth1, char[] booth2, char[] booth3)
    {
        int votesA = 0;
        int votesB = 0;

        if(booth1 != null)
        {
            for(int i = 0; i < booth1.length; i++)
            {
                if(booth1[i] == 'A')
                    votesA++;
                else if(booth1[i] == 'B')
                    votesB++;
            }
        }

        if(booth2 != null)
        {
            for(int i = 0; i < booth2.length; i++)
            {
                if(booth2[i] == 'A')
                    votesA++;
                else if(booth2[i] == 'B')
                    votesB++;
            }
        }

        if(booth3 != null)
        {
            for(int i = 0; i < booth3.length; i++)
            {
                if(booth3[i] == 'A')
                    votesA++;
                else if(booth3[i] == 'B')
                    votesB++;
            }
        }

        if(votesA > votesB)
            return 'A';
        else if(votesB > votesA)
            return 'B';
        else
            return 'T';
    }

}

    

