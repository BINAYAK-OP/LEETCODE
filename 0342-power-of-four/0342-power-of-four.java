class Solution {
    public boolean isPowerOfFour(int n) {
        return (isPowerofTwo(n) && isSquare(n));
    }
    boolean isPowerofTwo(int n)
    {
        return (n>0 && (n & (n-1))==0);
    }
    boolean isSquare(long n)
    {
        long m=(long)Math.sqrt(n);
        return ((m*m)==n);
    }
}