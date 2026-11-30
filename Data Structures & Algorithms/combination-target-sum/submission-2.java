class Solution {
    List<List<Integer>> list = new ArrayList<>(); 
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        ArrayList<Integer> current = new ArrayList<>(); 
        dfs(nums, 0, current, target); 
        return list; 
    }

    public void dfs(int[] nums, int index, List<Integer> current, int remaining){
        if(remaining == 0){
            list.add(new ArrayList<>(current)); 
            return; 
        }
        if(index == nums.length || remaining < 0){
            return;
        }

        current.add(nums[index]); 
        dfs(nums, index, current, remaining-nums[index]); 

        current.remove(current.size()-1); 
        dfs(nums, index+1, current, remaining); 
    }
}
