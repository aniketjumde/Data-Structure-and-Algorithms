class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int left=0;
        int windowSum=0;
        int minSum=Integer.MAX_VALUE;

        for(int right=0;right<nums.length;right++)
        {
            windowSum+=nums[right];

            while (windowSum >= target) {

                minSum = Math.min(minSum, right - left + 1);

                windowSum -= nums[left];
                left++;
            }
        }

        return minSum==Integer.MAX_VALUE? 0 : minSum;
    }
}