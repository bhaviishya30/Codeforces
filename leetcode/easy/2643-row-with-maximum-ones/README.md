# Row With Maximum Ones

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a `m x n` binary matrix `mat`, find the  **0-indexed**  position of the row that contains the  **maximum**  count of  **ones,**  and the number of ones in that row.

In case there are multiple rows that have the maximum count of ones, the row with the  **smallest row number**  should be selected.

Return *an array containing the index of the row, and the number of ones in it.* 

 

Original
Java
 **Example 1:** 

```
Input: mat = [[0,1],[1,0]]
Output: [0,1]
Explanation: Both rows have the same number of 1's. So we return the index of the smaller row, 0, and the maximum count of ones (1). So, the answer is [0,1]. 

```

 **Example 2:** 

```
Input: mat = [[0,0,0],[0,1,1]]
Output: [1,2]
Explanation: The row indexed 1 has the maximum count of ones (2). So we return its index, 1, and the count. So, the answer is [1,2].

```

 **Example 3:** 

```
Input: mat = [[0,0],[1,1],[0,0]]
Output: [1,2]
Explanation: The row indexed 1 has the maximum count of ones (2). So the answer is [1,2].

```

 

 **Constraints:** 

- m == mat.length 
- n == mat[i].length 
- 1 <= m, n <= 100 
- mat[i][j] is either 0 or 1.

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 60.97%)  
**Memory:** 47.8 MB (beats 52.07%)  
**Submitted:** 2026-12-03T16:04:06.064Z  

```java
class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int maxOne=0;
        int idx=0;
        for(int i=0;i<mat.length;i++){
            int c=0;
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==1){
                    c++;
                }
            }
            if(c>maxOne){
            maxOne=c;
            idx=i;
            }
           
        }
        int[] ans = new int[2];
        ans[0]=idx;
        ans[1]=maxOne;

        return ans;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/row-with-maximum-ones/)