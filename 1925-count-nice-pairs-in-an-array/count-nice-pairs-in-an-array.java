class Solution {
    private int reverse(int num) {
    int rev = 0;

    while (num > 0) {
        int digit = num % 10;
        rev = rev * 10 + digit;
        num /= 10;
    }

    return rev;
}
    public int countNicePairs(int[] nums) {
        long count =0;
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<n;i++){
            int key = nums[i]-reverse(nums[i]);
            count+= map.getOrDefault(key,0);
            map.put(key,map.getOrDefault(key,0)+1);

        }


        return (int)(count%1000000007);
        
    }
}