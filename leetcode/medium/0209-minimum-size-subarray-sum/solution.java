class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int sum=0;
        int s = 0;
        int e =0;
        for(;e<nums.length;e++){
            sum+=nums[e];
            
            while(sum>=target){
                int len = e-s+1;
                min=Math.min(min,len);
                sum-=nums[s++];
            }
            

        }
        return min==Integer.MAX_VALUE?0:min;
        
    }
}