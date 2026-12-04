/*
What am I building? This is the path.
A list<Integer> of the numbers which sum up to be the target

What choices do I have right now? This becomes the loop.
The choices are either to add the same number or the next number into the list

When is it complete? This is the base case, where you save a copy.
When the sum of the integers in the list is equal to target

When is it dead? This is pruning, where you return early.
When there are no more combinations that sum up to be the target

Alright so the code that we are writing
We are basically going to be recursively going through the array.
We are going to start from the first index then when we are going to be recursing we are going to give it the option to either go from there or the next one
We will have a difference 
We will have a path which 
Once the difference is zero we save it to res if more than res then we just move forward



*/


class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(0, nums, new ArrayList<>(), res, target);
        return res;
    }

    private void dfs(int start, int[] nums, List<Integer> path, List<List<Integer>> res, int difference) {
        if (difference < 0) {
            return;
        } else if (difference == 0) {
            res.add(new ArrayList<>(path));
        } else {
            for (int i = start; i < nums.length; i++) {
                path.add(nums[i]);
                dfs(i, nums, path, res, difference - nums[i]);
                path.remove(path.size() - 1);
            }
        }

    }
}
