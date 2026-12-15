# Longest Substring Without Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, find the length of the  **longest**   **substring**  without duplicate characters.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

```

 **Example 2:** 

```
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

```

 **Example 3:** 

```
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

```

 

 **Constraints:** 

- 0 <= s.length <= 105
- s consists of English letters, digits, symbols and spaces.

## Solution

**Language:** Java  
**Runtime:** 58 ms (beats 66.62%)  
**Memory:** 47.3 MB (beats 73.51%)  
**Submitted:** 2026-12-15T05:12:15.948Z  

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {

       HashSet<Character> set=new HashSet<>();

       int left=0; 
       int maxLen=0;

       for(int right=0;right<s.length();right++)
       {
            char ch=s.charAt(right);

            while(set.contains(ch))
            {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);

            maxLen=Math.max(maxLen,right-left+1);
       }

       return maxLen;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)