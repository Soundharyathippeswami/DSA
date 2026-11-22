import java.util.Arrays;

public class tasks 
{
    static int[] sumOfDigits(int nums[])
    {
        if(nums==null||nums.length==0)
        {
           return new int[0];

        }
        int result[]=new int[nums.length];
        for(int i=0;i<nums.length ;i++)
        {
            int num=nums[i];
            int sum=0; 

            while(num>0)
            {
                int digit=num%10;
                sum=sum+digit;
                num=num/10;


            }
            result[i]=sum;
        }
        return result;
    }
    static int transcationgreaterthan10000(int []transaction)
    {
        if(transaction==null||transaction.length==0){
            return 0;
        }
        int count=0;

        for(int i=0;i<transaction.length;i++)
        {
            if(transaction[i]> 10000 &&transaction[i]%2==0)
            {
                count++;

            }
        }
        return count;
    }
    static int logestStreakogdays(int []saless)
    {
    int currentcount=1;
    int maxcount=1;
    
        for(int i=1;i<saless.length;i++)
        {
            if(saless[i]>saless[i-1])
                {
                    
                   currentcount++;
                }
                   else

                    {
                        currentcount=1;
                        
                    }
                    if(currentcount>maxcount)
                    {
                        maxcount=currentcount;
                    }
         }
         return maxcount;
    }
    static int salaryProblem(int []salary)
    {
        if(salary==null||salary.length==0)
        {
            return 0;

        }
        int sum=0;
        for(int i=0;i<salary.length;i++)
        {
            if(salary[i]>20000 && salary[i]%5000==0)
            {
            sum=sum+salary[i];
            }
        }
        return sum;


    }







    static int[] getPassingmarks(int[] marks)
    {
        if(marks==null||marks.length==0)
        {
            return new int[0];

        }

        int marksreturn[]=new int[marks.length];
        int j=0;

        for(int i=0;i<marks.length;i++)
        {
            if(marks[i]>=35)
            {
                marksreturn[j]=marks[i];
                j++;

            }

        }
        return Arrays.copyOf(marksreturn,j);
       
    
       
    }
    static int countofpositivedigits(int nums[])
    {
        if(nums==null||nums.length==0)
        {
            return 0;
        }
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>0)
            {
                count++;
            }
        }
        return count;
    }









    public static void main(String[]args)
    {
        int nums[]={123,45,9,208};
        
        int []result=sumOfDigits(nums);
        System.out.println(Arrays.toString(result));
        int[] marks={25,80,35,12,60,30,45};
        int[] marksof=getPassingmarks(marks);
        System.out.println(Arrays.toString(marksof));
        System.out.println();
    }



    
}
