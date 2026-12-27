# Maximum Product of Three Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums`.

Find three numbers whose product is **maximum** and return the **maximum** product.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,2,-3]

 **Output:** -6

 **Explanation:** 

The only three numbers are 1, 2, and -3, so the maximum product is `1 *2* -3 = -6`.

 **Example 2:** 

 **Input:** nums = [1,2,3,4]

 **Output:** 24

 **Explanation:** 

The largest product comes from the three greatest numbers: `2 *3* 4 = 24`.

 **Example 3:** 

 **Input:** nums = [-1,-2,-3]

 **Output:** -6

 **Explanation:** 

The only three numbers are -1, -2, and -3, so the maximum product is `(-1) *(-2)* (-3) = -6`.

 

 **Constraints:** 

- `3 <= nums.length <= 104`
- `-1000 <= nums[i] <= 1000`

## Solution

**Language:** Java  
**Runtime:** 16 ms (beats 44.32%)  
**Memory:** 47.6 MB (beats 50.54%)  
**Submitted:** 2026-12-27T11:45:53.056Z  

```java
class Solution {
    public int maximumProduct(int[] nums) {
        
          Arrays.sort(nums);

        int n = nums.length;

        int prod1 = nums[n-1] * nums[n-2] * nums[n-3];

        int prod2 = nums[0] * nums[1] * nums[n-1];

        return Math.max(prod1, prod2);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-product-of-three-numbers/)