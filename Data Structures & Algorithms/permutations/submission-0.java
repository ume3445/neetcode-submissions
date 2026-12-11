/*
Alright so this question is permutations
The array is full of unique integers and I need to provide all possible permuatations
and return them in any order

A permutation is when I take the numbers and return them in unique orders. 
Alright so I can't think of anyway to do this through backtracking. What does backtracking do. It goes down to every path and then comes back. 


What am I building?
A List<Integer> path holding the ordering so far.
What are my choices right now?
Every number in nums that isn't already in path. Loop from 0 every time and skip it if path.contains(nums[i]).
When is it complete?
When path.size() == nums.length, meaning all slots are full. Save a copy and return.
When is it dead?
Never. Any partial ordering can always be finished, so there's no pruning.

*/

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int[] nums, List<Integer> path, List<List<Integer>> res) {
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (path.contains(nums[i])) {
                continue;
            } else {
                path.add(nums[i]);
            }
            dfs(nums, path, res);
            path.remove(path.size() - 1);
        }
    }
}
