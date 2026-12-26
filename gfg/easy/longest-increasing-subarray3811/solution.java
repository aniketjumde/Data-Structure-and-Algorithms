class Solution {
    public ArrayList<Integer> longIncSubArr(int[] arr) {
        // code here
        ArrayList<Integer> list=new ArrayList<>();
        
        int maxlen=1;
        int startIndex=0;
        int len=1;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>arr[i-1])
            {
                len++;
            }
            else
            {
                len=1;
            }
            
            if(len>maxlen)
            {
                maxlen=len;
                startIndex=i-maxlen+1;
            }
        }
        
        for(int i=startIndex;i<startIndex+maxlen;i++)
        {
            list.add(arr[i]);
        }
        
        return list;
    }
}