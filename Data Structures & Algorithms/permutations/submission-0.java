class Solution {
    List<List<Integer>> list = new ArrayList<>(); 
    

    public List<List<Integer>> permute(int[] nums) {
        ArrayList<Integer> current = new ArrayList<>(); 
        boolean[] used = new boolean[nums.length];
        dfs(nums, 0, current, used); 
        return list; 
    }

    public void dfs(int[] nums, int start, List<Integer> current, boolean[] array){
        if(current.size() == nums.length){
            list.add(new ArrayList<>(current)); 
            return; 
        }
        for(int i=0; i < nums.length; i++){
            if(array[i] == true){
                continue; 
            }
            current.add(nums[i]); 
            array[i] = true; 

            dfs(nums, i+1, current, array); 

            current.remove(current.size() - 1); 
            array[i] = false; 
        }
    }
}
