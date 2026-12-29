class Solution {
    public long countCompleteDayPairs(int[] hours) {
        long count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int t : hours) {
            int r = Math.floorMod(t, 24);
            int complement = (24 - r) % 24;
            count += map.getOrDefault(complement, 0);
            map.put(r, map.getOrDefault(r, 0) + 1);
        }
        return count;

    }
}