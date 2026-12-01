class Solution {
    List<List<Integer>> list = new ArrayList<>(); 

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums); 

        List<Integer> current = new ArrayList<>(); 
        dfs(nums, 0, current); 
        return list;
    }

    public void dfs(int[] nums, int start, List<Integer> current){

        for(int i = start; i<nums.length; i++){
            if(i > start && nums[i] ==  nums[i-1]){
                continue; 
            }
            current.add(nums[i]);
            dfs(nums, i+1, current); 
            current.remove(current.size() - 1); 
            

        }
        list.add(new ArrayList<>(current));
    }
}
