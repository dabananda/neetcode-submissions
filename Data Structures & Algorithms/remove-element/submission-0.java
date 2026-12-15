class Solution {
    public int removeElement(int[] nums, int val) {
        int n = nums.length, ans = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == val) {
                ans++;
            }
        }
        int j = n - 1;
        for (int i = 0; i < n; i++) {
            if (nums[i] == val) {
                while (j >= i) {
                    if (nums[j] != val) {
                        int temp = nums[j];
                        nums[j] = nums[i];
                        nums[i] = temp;
                        break;
                    }
                    j--;
                }
            }
        }
        return n - ans;
    }
}