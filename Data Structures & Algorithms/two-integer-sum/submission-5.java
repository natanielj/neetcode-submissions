class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Array of Integers and a target sum
        // need two indices from the array that sum to target
        int twoSum[] = new int[2];
        Map<Integer, Integer> allNums = new HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (allNums.get(diff) != null) {
                twoSum[0] = allNums.get(diff);
                twoSum[1] = i;
            } else {
                allNums.put(nums[i], i);
            }
        }
        return twoSum;
    }
}
