class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int l = 0;
        int r = n - 1;
        int i = n - 1;
        while(l <= r) {
            int rs = nums[r] * nums[r];
            int ls = nums[l] * nums[l];

            if(rs >= ls) {
                res[i] = rs;
                r--;
            }
            else {
                res[i] = ls;
                l++;
            }

            i--;
        }
        return res;
    }
}