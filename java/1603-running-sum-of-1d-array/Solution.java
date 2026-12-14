class Solution {
    public int[] runningSum(int[] nums) {
        int res[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int s=0;
            for(int j=0;j<i+1;j++){
                    s+=nums[j];
            }
            res[i]=s;

        }    
        return res;     }
}