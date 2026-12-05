public class CheckEvenOdd {
    
    public static void main(String args[])
    {
        int n=6;
        // In Bitwise Number Even number last digit is always 0   2: 0010  4: 0100
        // In Odd always 1   1:0001 3:0011 5:0101

        if((n&1)==0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }
    }
}
