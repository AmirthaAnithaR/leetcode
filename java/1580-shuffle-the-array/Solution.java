class Solution {
    public int[] shuffle(int[] nums, int n) {
        int num=nums.length;
        int a[]=new int[num];
        int i=0;int j=num/2;
        for(int c=0;c<num;c+=2){
            a[c]=nums[i++];
            a[c+1]=nums[j++];
        }
        return a;


    }
}