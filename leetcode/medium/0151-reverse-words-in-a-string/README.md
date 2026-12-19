# Reverse Words in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an input string `s`, reverse the order of the **words**.

A **word** is defined as a sequence of non-space characters. The **words** in `s` will be separated by at least one space.

Return *a string of the words in reverse order concatenated by a single space.* 

 **Note** that `s` may contain leading or trailing spaces or multiple spaces between two words. The returned string should only have a single space separating the words. Do not include any extra spaces.

 

Original
Java
 **Example 1:** 

```
Input: s = "the sky is blue"
Output: "blue is sky the"

```

 **Example 2:** 

```
Input: s = " hello world "
Output: "world hello"
Explanation: Your reversed string should not contain leading or trailing spaces.

```

 **Example 3:** 

```
Input: s = "a good example"
Output: "example good a"
Explanation: You need to reduce multiple spaces between two words to a single space in the reversed string.

```

 

 **Constraints:** 

- `1 <= s.length <= 104`
- `s` contains English letters (upper-case and lower-case), digits, and spaces `' '`.
- There is **at least one** word in `s`.

 

 **Follow-up:** If the string data type is mutable in your language, can you solve it  **in-place**  with `O(1)` extra space?

## Solution

**Language:** Java  
**Runtime:** 8 ms (beats 42.57%)  
**Memory:** 43.9 MB (beats 56.95%)  
**Submitted:** 2026-12-19T12:35:59.462Z  

```java
class Solution {
    public String reverseWords(String s) {

    s = s.trim();

    if (s.isEmpty()) 
    {
        return "";
    }


    String str[]=s.split("\\s+");

    int l=0;
    int r=str.length-1;

    while(l<r)
    {
        String temp=str[l];
        str[l]=str[r];
        str[r]=temp;

        l++;
        r--;
    }

        return String.join(" ", str);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-words-in-a-string/)