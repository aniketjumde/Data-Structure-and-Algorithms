# Longest Increasing Subarray

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** of integers. Find the longest contiguous subarray in which each element is strictly greater than the one before it. If multiple subarrays have the same maximum length, return the first one.

 **Examples:** 

```
Input: arr[] = [5, 6, 3, 5, 7, 8, 9, 1, 2]
Output: [3, 5, 7, 8, 9]
Explanation: here the subarray arr[2:6] = [3, 5, 7, 8, 9] is longest subarray to follow strictly increasing order.
``` ```
Input: arr[] = [12, 13, 1, 5, 4, 7, 8, 10, 10, 11]
Output: [4, 7, 8, 10]
Explanation: here the subarray arr[4:7] = [4, 7, 8, 10] is longest subarray to follow strictly increasing order.
```

## Solution

**Language:** Java  
**Runtime:** 0.5 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T13:49:08.419Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-increasing-subarray3811/1)