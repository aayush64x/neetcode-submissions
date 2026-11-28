class Solution {
    List<List<Integer>> list = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<Integer> current = new ArrayList<>();
        dfs(nums, 0, current, target);
        return list;
    }

    public void dfs(int[] nums, int index, List<Integer> current, int remaining) {

        // Found a valid combination
        if (remaining == 0) {
            list.add(new ArrayList<>(current));
            return;
        }

        // Invalid path
        if (index == nums.length || remaining < 0) {
            return;
        }

        // INCLUDE: Stay at the same index (reuse allowed)
        current.add(nums[index]);
        dfs(nums, index, current, remaining - nums[index]);

        // BACKTRACK
        current.remove(current.size() - 1);

        // EXCLUDE: Move to the next index
        dfs(nums, index + 1, current, remaining);
    }
}