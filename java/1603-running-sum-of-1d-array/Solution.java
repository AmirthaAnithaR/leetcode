class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            int s=0;
            for(int j=0;j<i+1;j++){
                s+=nums[j];
            }
            a[i]=s;
        }
        return a;

    }
}