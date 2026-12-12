/*
Generate Parentheses question
1 equals to ()
so basically two would equate to 2x( and 2x) and then you have to create their subsets without 
the empty subset that we have in the subset problem.
Wait it can not work like that since whenever it opens it needs to close aswell.

Two ints one for ( and then one for this )
*/


class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        dfs(n, 0, 0, res, new StringBuilder());
        return res;
    }

    private void dfs(int n, int open, int close, List<String> res, StringBuilder sb) {
        if (close == n && open == n) {
            res.add(sb.toString());
        }

        if (open < n) {
            sb.append("(");
            dfs(n, open + 1, close, res, sb);
            sb.deleteCharAt(sb.length() - 1);
        }

        if (open > close) {
            sb.append(")");
            dfs(n, open, close + 1, res, sb);
            sb.deleteCharAt(sb.length() - 1);
        }

    }
}
