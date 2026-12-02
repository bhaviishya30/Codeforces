# Subarray Sum Equals K

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers `nums` and an integer `k`, return  *the total number of subarrays whose sum equals to*  `k`.

A subarray is a contiguous  **non-empty**  sequence of elements within an array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,1], k = 2
Output: 2

```

 **Example 2:** 

```
Input: nums = [1,2,3], k = 3
Output: 2

```

 

 **Constraints:** 

- 1 <= nums.length <= 2 * 104
- -1000 <= nums[i] <= 1000
- -107 <= k <= 107

## Solution

**Language:** Java  
**Runtime:** 1568 ms (beats 8.07%)  
**Memory:** 48.2 MB (beats 66.61%)  
**Submitted:** 2026-12-02T15:05:06.514Z  

```java
class Solution {
    public int subarraySum(int[] nums, int k) {
       int sum=0;
       int  count=0;
       for(int i=0;i<nums.length;i++){
        sum=0;
        for(int j=i;j<nums.length;j++){
            sum=sum+nums[j];
            if(sum==k){
                count++;
            }
            
        }
       }
       return count;
}
}
```

---

[View on LeetCode](https://leetcode.com/problems/subarray-sum-equals-k/)