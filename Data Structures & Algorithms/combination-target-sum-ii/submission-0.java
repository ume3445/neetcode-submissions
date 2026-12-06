
/*
Alright so I have an array of integers  which will have duplicates and a target we need to return a list of all unique combinations of candidates where the chosen numbers sum to target
Each number can only be chosen once  duplicate numbers are allowed but the same index can not be added again
And if we have all 4 
What are we building? This is the path.
A list of integers which will contain the path
The main thing that I believe is change here that we can't have duplicate answers

so like if we have [2,2,2,2,2,2,2] target 8
There will only be one [2,2,2,2] and no more
The choices that I have right now are move onto the next index and check from there
It is complete when the sum of the path is equal to target
It should return early when there are no more unique combinations that equal to the target



*/

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(0, candidates, target, res, new ArrayList<>());
        return res;
    }

    private void dfs(int start, int[] candidates, int difference, List<List<Integer>> res, List<Integer> path) {
        if (difference < 0) {
            return;
        } else if (difference == 0) {
            res.add(new ArrayList<>(path));
        } else {
            for (int i = start; i < candidates.length; i++) {
                if (i > start && candidates[i-1] == candidates[i]) {
                    continue;
                }
                path.add(candidates[i]);
                dfs(i + 1, candidates, difference - candidates[i], res, path);
                path.remove(path.size() - 1);
            }
        }
    }
}
