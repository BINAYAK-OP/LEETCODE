class Solution {
    public boolean isPowerOfTwo(int n) {
        // int i=0;
        // while(i<31)
        // {
        //     if(1<<i==n)
        //     return true;
        //     i++;
        // }
        // return false;
        return n>0 && (n & (n-1))==0;
    }
}