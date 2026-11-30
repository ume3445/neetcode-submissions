class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(0, new ArrayList<>(), nums, res);
        return res;
    }

    private void dfs(int start, List<Integer> path, int[] nums, List<List<Integer>> res)
    {
        res.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            dfs(i + 1, path, nums, res);
            path.remove(path.size() - 1);
        }
    }
}
