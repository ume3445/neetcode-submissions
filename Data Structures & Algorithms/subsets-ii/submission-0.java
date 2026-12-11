/*
What am I building?
A List<Integer> path which will hold the subets
What are my choices right now?
The choice is to add the next number or skip it
When is it complete?
It is complete when everything in the array has been gone through
When is it dead?
It is dead when everything in the array has been gone through
*/

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        dfs(0, new ArrayList<>(), res, nums);
        return res;
    }

    private void dfs(int start, List<Integer> path, List<List<Integer>> res, int[] nums) {
        res.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            } else {
                path.add(nums[i]);
                dfs(i + 1, path, res, nums);
                path.remove(path.size() - 1);
            }
        }
    }
}
