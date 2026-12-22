import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        
        int T=Integer.parseInt(br.readLine());
        
        while(T-->0)
        {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int a=Integer.parseInt(st.nextToken());
            int b=Integer.parseInt(st.nextToken());
            int x=Integer.parseInt(st.nextToken());
            int y=Integer.parseInt(st.nextToken());

           double aSpeed = (double) a / x;
            double bSpeed = (double) b / y;

            
            if(aSpeed==bSpeed)
            {
                System.out.println("Both");
            }
            else if(aSpeed<bSpeed)
            {
                System.out.println("Chef");
            }
            else
            {
                System.out.println("Chefina");
            }
        }
	}
}
