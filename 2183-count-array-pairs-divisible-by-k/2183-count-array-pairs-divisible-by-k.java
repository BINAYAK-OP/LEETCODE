
class Solution {
    public long countPairs(int[] nums, int k) {
        HashMap<Long,Long> map = new HashMap<>();
        long pairs = 0;

        for(int num : nums)
        {
            long g = gcd(num,k);

            for(long key : map.keySet())
            {
                if((g*key)%k == 0)
                {
                    pairs += map.get(key);
                }
            }

            map.put(g,map.getOrDefault(g,0L)+1);
        }

        return pairs;
    }

    public long gcd(long a,long b)
    {
        if(b==0)
            return a;

        return gcd(b,a%b);
    }
}
