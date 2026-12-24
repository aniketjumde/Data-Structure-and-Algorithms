class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        Arrays.sort(strs);

        String first=strs[0];
        String last=strs[strs.length-1];

        while(!last.startsWith(first))
        {
            first=first.substring(0,first.length()-1);
        }

        return first;
    }
}