import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc=new Scanner(System.in);
       
        int T=sc.nextInt();
        
        while(T-->0)
        {
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=sc.nextInt();
            int d=sc.nextInt();
            
            if((a+c) == (b+d))
            {
                System.out.println("YES");
            }
            else
            {
                System.out.println("NO");
            }
        }
	}
}
