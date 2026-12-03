class Solution {
    public int dominantIndex(int[] nums) {
        int ans = -1;
        int max = nums[0];
        int secondMax = Integer.MIN_VALUE;
        int temp = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
                temp = i;
            }
        }
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] > secondMax && nums[j] != max) {
                secondMax = nums[j];
            }
        }
        if (max >= secondMax * 2) {
            ans = temp;
        }
        return ans;
    }
}