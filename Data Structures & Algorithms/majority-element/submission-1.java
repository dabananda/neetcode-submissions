class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length, cnt = 0, max = 0;
        for (int i = 0; i < n; i++) {
            if (cnt == 0) max = nums[i];
            if (nums[i] == max) cnt++;
            else cnt--;
        }
        return max;
    }
}