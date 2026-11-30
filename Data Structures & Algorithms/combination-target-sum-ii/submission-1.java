class Solution {
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        List<Integer> current = new ArrayList<>();
        dfs(candidates, 0, current, target);

        return result;
    }

    public void dfs(int[] candidates, int start,
                    List<Integer> current, int remaining) {

        // Base case
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {

            // Skip duplicates at the same recursion level
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Since sorted, no later candidate can work either
            if (candidates[i] > remaining) {
                break;
            }

            // Make a choice
            current.add(candidates[i]);

            // Explore
            dfs(candidates, i + 1, current,
                remaining - candidates[i]);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}