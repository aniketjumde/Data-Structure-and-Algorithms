# Spiral Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an `m x n` `matrix`, return *all elements of the* `matrix` *in spiral order*.

 

Original
Java
 **Example 1:** 

```
Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
Output: [1,2,3,6,9,8,7,4,5]

```

 **Example 2:** 

```
Input: matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
Output: [1,2,3,4,8,12,11,10,9,5,6,7]

```

 

 **Constraints:** 

- `m == matrix.length`
- `n == matrix[i].length`
- `1 <= m, n <= 10`
- `-100 <= matrix[i][j] <= 100`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.8 MB (beats 10.18%)  
**Submitted:** 2026-12-25T12:08:31.539Z  

```java
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int srow = 0, erow = m - 1;
        int scol = 0, ecol = n - 1;
        List<Integer> result=new ArrayList<>();
        while(srow<=erow && scol<=ecol)
        {
            //Top
            for(int j=scol;j<=ecol;j++)
            {
                result.add(matrix[srow][j]);
            }

            //right
            for(int i=srow+1;i<=erow;i++)
            {
                result.add(matrix[i][ecol]);
            }

            //bottom
            for(int j=ecol-1;j>=scol;j--)
            {
                if(srow==erow)
                {
                    break;
                }
                
                result.add(matrix[erow][j]);

            }

            //left
            for(int i=erow-1;i>=srow+1;i--)
            {
                if(scol==ecol)
                {
                    break;
                }

                result.add(matrix[i][scol]);
            }

            srow++;
            ecol--;
            erow--;
            scol++;
         
        }

        return result;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/spiral-matrix/)