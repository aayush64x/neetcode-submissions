class Solution {
    List<List<Integer>> list = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> current = new ArrayList<>();
        dfs(nums, 0, current);
        return list;
    }

    public void dfs(int[] nums, int index, List<Integer> current) {
        if (index == nums.length) {
            list.add(new ArrayList<>(current));
            return;
        }

        // Include current number
        current.add(nums[index]);
        dfs(nums, index + 1, current);

        // Backtrack: remove current number
        current.remove(current.size() - 1);

        // Don't include current number
        dfs(nums, index + 1, current);
    }
}