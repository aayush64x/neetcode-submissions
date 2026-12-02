class Solution {
    int sum = 0;

    public int subsetXORSum(int[] nums) {
        List<Integer> current = new ArrayList<>();
        dfs(nums, 0, current);
        return sum;
    }

    public void dfs(int[] nums, int start, List<Integer> current) {

        if (start == nums.length) {
            int xor = 0;

            for (int num : current) {
                xor ^= num;
            }

            sum += xor;
            return;
        }

        // Include current number
        current.add(nums[start]);
        dfs(nums, start + 1, current);

        // Backtrack
        current.remove(current.size() - 1);

        // Exclude current number
        dfs(nums, start + 1, current);
    }
}