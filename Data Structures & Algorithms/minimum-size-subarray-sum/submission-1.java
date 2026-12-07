class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low = 0 ;
        int high = 0 ;
        int sum = 0 ;
        int minlen = Integer.MAX_VALUE ;
        while(high<nums.length){
             sum += nums[high];
            while(sum>=target){
                int len = high - low + 1 ;
                minlen = Math.min(minlen , len);
                sum -= nums[low];
                low++ ;
            }
            high++;
        }
        if(minlen==Integer.MAX_VALUE){
            return 0 ;
        }
     return minlen ;
    }
}