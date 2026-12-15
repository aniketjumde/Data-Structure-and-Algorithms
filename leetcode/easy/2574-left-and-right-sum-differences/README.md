# Left and Right Sum Differences

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a  **0-indexed**  integer array `nums` of size `n`.

Define two arrays `leftSum` and `rightSum` where:

- leftSum[i] is the sum of elements to the left of the index i in the array nums. If there is no such element, leftSum[i] = 0.
- rightSum[i] is the sum of elements to the right of the index i in the array nums. If there is no such element, rightSum[i] = 0.

Return an integer array `answer` of size `n` where `answer[i] = |leftSum[i] - rightSum[i]|`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [10,4,8,3]
Output: [15,1,11,22]
Explanation: The array leftSum is [0,10,14,22] and the array rightSum is [15,11,3,0].
The array answer is [|0 - 15|,|10 - 11|,|14 - 3|,|22 - 0|] = [15,1,11,22].

```

 **Example 2:** 

```
Input: nums = [1]
Output: [0]
Explanation: The array leftSum is [0] and the array rightSum is [0].
The array answer is [|0 - 0|] = [0].

```

 

 **Constraints:** 

- 1 <= nums.length <= 1000
- 1 <= nums[i] <= 105

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 99.19%)  
**Memory:** 45.7 MB (beats 94.68%)  
**Submitted:** 2026-12-15T07:57:43.892Z  

```java
class Solution {
    public int[] leftRightDifference(int[] nums) {
        
        int[] leftSum=new int[nums.length];

        int[] rightSum=new int[nums.length];

        leftSum[0]=0;
        for(int i=1;i<nums.length;i++)
        {
            leftSum[i]=leftSum[i-1]+nums[i-1];
        }

        int n=nums.length;
        rightSum[n-1]=0;

        for(int i=n-2;i>=0;i--)
        {
            rightSum[i]=rightSum[i+1]+nums[i+1];
        }

        for(int i=0;i<n;i++)
        {
            nums[i]=Math.abs(leftSum[i]-rightSum[i]);
        }

        return nums;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/left-and-right-sum-differences/)