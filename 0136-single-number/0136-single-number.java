class Solution {
    public int singleNumber(int[] nums) {
        int xor=0;
        for(int key:nums)
        {
            xor=xor^key;
        }
        return xor;
    }
}