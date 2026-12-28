/*
So now we essentially now we have 2 which will have abc and then 3 which will have def
Now if you have 2,3 you will essentially hae ad ae af then ba
so the path would look something like you will have two different array'

What am I building? That's the path.
The path that we are building is basically a list of strings which has all the possible letter combinations typed out by that specific number 
What are my choices right now? That becomes the loop.
the choices right now are so lets say we have 3 and 4 we start with three since it was typed out first we take that we take the first loop to loop over def and then we loop over ghi once we have looped over and then that is how our loops work
When is it complete? That's the base case, where you save a copy.
it is complete when the inner loop is done
When is it dead? That's pruning, where you skip or return early.
It is dead when the inner iteration has been done thrice.
*/

class Solution {
    String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits.length() == 0) {
            return res;
        }

        dfs(digits, 0, new StringBuilder(), res);
        return res;
    }

    private void dfs(String digits, int k, StringBuilder sb, List<String> res) {
        if (k == digits.length()) {
            res.add(sb.toString());
            return;
        }

        String temp = map[digits.charAt(k) - '0'];

        for (int i = 0; i < temp.length(); i++) {
            sb.append(temp.charAt(i));
            dfs(digits, k+1, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
