import java.util.*;
public class Primeno
{
    public static void main(String[] args)
        {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            primenoofndigit(n);
            sc.close();



        }
         public static void primenoofndigit(int n)
        {
            int count=0;
            int num=2;
            while(count<n)
            {
                boolean isprime=true;


                for(int i=2;i*i<=num;i++)
                {
                    if(num%i==0)
                    {
                        isprime=false;
                        break;
                    }


                }
                if(isprime)
                {
                    System.out.print(num+" ");
                    count++;
                }
                num++;
            }
            

        }
    
    
}
