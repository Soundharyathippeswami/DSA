import java.util.Arrays;
public class countOcciurance 
{
    public static int Linearsearch(int nums[],int key)
    {
        if(nums==null||nums.length==0)
        {
            return 0;
        }
        int count=0;
        

        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==key)
            {
                count++;
            }
        }
        return count;

    }
    public static int findLastOccurrence(int[] nums, int key) {
    if (nums == null || nums.length == 0) {
        return -1;
    }

    int lastIndex = -1;

    for (int i = 0; i < nums.length; i++) {
        if (nums[i] == key) {
            lastIndex = i;
        }
    }

    return lastIndex;
}
public static int[] findLastOccuranceandFirstOccurance(int[]nums,int key)
{
    int firstindex=-1;
    int lastindex=-1;
    if(nums==null||nums.length==0)
    {
        return new int[]{-1, -1};
    }
    for(int i=0;i<nums.length;i++)
    {
        if(nums[i]==key)
        {
            if(firstindex==-1)
            {
                firstindex=i;
            }
            lastindex=i;
        }
    }return new int[]{firstindex,lastindex};
}

    public static void main(String[]args)
    {
       int nums[]={10,20,10,10,30,10,70,10};
       int key=10;
       int count=Linearsearch(nums, key);
       System.out.println(count);
       int lastIndex=findLastOccurrence( nums,  key);
       System.out.println(lastIndex);
       int result[]=findLastOccuranceandFirstOccurance(nums, key);
       System.out.println(Arrays.toString(result));
       System.out.println("First Index="+result[0]);
       System.out.println("last Index="+result[1]);

       

    }
    
}
