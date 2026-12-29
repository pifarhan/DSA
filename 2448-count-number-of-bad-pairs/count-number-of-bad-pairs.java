class Solution {
    public long countBadPairs(int[] nums) {
        long count =0;
        int n = nums.length;
        long totalPair = (long) n*(n-1)/2;
        
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0; i<n;i++) {
            int key = nums[i]-i;
            count += map.getOrDefault(key,0);
            map.put(key,map.getOrDefault(key,0)+1);
        }
        return totalPair - count;
        
    }
}