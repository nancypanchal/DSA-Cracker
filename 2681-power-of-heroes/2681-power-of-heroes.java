class Solution {
    public int sumOfPower(int[] nums) {
        final int MOD = 1_000_000_007;
        Arrays.sort(nums);      
        long totalPower = 0;
        long minSum = 0; 
        for (int num : nums) {
            long x = num;
            long maxSq = (x * x) % MOD;
            long currentContribution = (maxSq * ((x + minSum) % MOD)) % MOD;
            totalPower = (totalPower + currentContribution) % MOD;
            minSum = (minSum * 2 + x) % MOD;
        }        
        return (int) totalPower;
    }
}