class Solution {
    public int countDigits(int num) {
        int i=0;
    int rem,t=num;
    while(num!=0){
        rem=num%10;
        if(t%rem==0){
            i++;
        }
        num=num/10;
    }
    return i;
    }
}