class Solution {
    public int hammingDistance(int x, int y) {
        
        int xor=x^y;
        String str = Integer.toBinaryString(xor);

        int count=0;
        for(char ch:str.toCharArray())
        {
            if(ch=='1')
            {
                count++;
            }
        }

        return count;
    }
}