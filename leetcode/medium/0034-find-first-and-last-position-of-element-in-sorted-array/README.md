# Find First and Last Position of Element in Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers `nums` sorted in non-decreasing order, find the starting and ending position of a given `target` value.

If `target` is not found in the array, return `[-1, -1]`.

You must write an algorithm with `O(log n)` runtime complexity.

 

Original
Java
 **Example 1:** 

```
Input: nums = [5,7,7,8,8,10], target = 8
Output: [3,4]

```

 **Example 2:** 

```
Input: nums = [5,7,7,8,8,10], target = 6
Output: [-1,-1]

```

 **Example 3:** 

```
Input: nums = [], target = 0
Output: [-1,-1]

```

 

 **Constraints:** 

- 0 <= nums.length <= 105
- -109 <= nums[i] <= 109
- nums is a non-decreasing array.
- -109 <= target <= 109

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 47.7 MB (beats 49.93%)  
**Submitted:** 2026-12-13T12:28:10.043Z  

```java
class Solution {
    public int[] searchRange(int[] nums, int target) {
      int f=firstindex(nums,target);
     int l= secondindex(nums,target);

        return new int[]{f,l};
        
    }
    int firstindex(int[] nums,int target){
        int l=0;
        int r=nums.length-1;
        int f= -1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]==target){
                f=mid;
                r=mid-1;
            }
            else if(target>nums[mid]){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return f;
    }
     int secondindex(int[] nums,int target){
        int l=0;
        int r=nums.length-1;
        int f= -1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]==target){
                f=mid;
                l=mid+1;
            }
            else if(target>nums[mid]){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return f;
    }
    
   
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)