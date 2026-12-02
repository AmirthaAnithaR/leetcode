class Solution {
    public int pivotIndex(int[] nums) {
        int rs=0;
        for(int i=0;i<nums.length;i++){
            rs+=nums[i];
        }int ls=0;
        for(int j=0;j<nums.length;j++){
            rs-=nums[j];
            
            if(ls==rs){
                return j;
            }
            ls+=nums[j];
        }
        return -1;
    }
}