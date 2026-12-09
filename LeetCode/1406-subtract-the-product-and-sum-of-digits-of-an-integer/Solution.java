class Solution {
    public int subtractProductAndSum(int n) {
        int r=0;
        int s=0;int m=1;
        while(n!=0){
              r=n%10;
              s+=r;
              m*=r;
              n/=10;
        }
        return m-s;
    }
}